package com.example.jetty.servlet;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.module.SimpleModule;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class OrdersStreamingServlet extends HttpServlet {

    private JsonGenerator _gen;
    // single ObjectMapper for the servlet — reuse for performance
    private final ObjectMapper mapper = createMapper();

    private static ObjectMapper createMapper() {
        ObjectMapper m = new ObjectMapper();
        // custom serializers
        SimpleModule module = new SimpleModule();
        module.addSerializer(OrdersStreamingServlet.Payment.class, 
            new PaymentSerializer()); 
        // module.addSerializer(Order.class, new OrderSerializer());
        m.registerModule(module);
        return m;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        // use chunked transfer automatically when Content-Length is not set
        JsonFactory factory = new JsonFactory();

        try (JsonGenerator gen = factory.createGenerator(response.getOutputStream(), JsonEncoding.UTF8)) {
            this._gen = gen;
            gen.writeStartObject();

            process();

            gen.writeEndObject();
            gen.flush();
            this._gen = null;

        } catch (IOException e) {
            // if an error happens while streaming, send an error if not committed
            if (!response.isCommitted()) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
            // otherwise the connection will be broken and client will see truncated JSON
        }
    }

    /**
     * Main logic
     */
    void process() throws IOException {
        // call typed variant (uses writerFor(Order.class) for best performance)
        sendArray("orders", getOrders(),  Order.class);
        sendArray("payments", getPayments(), Payment.class);
        sendInteger("total", 1000);
        sendString("version", "v2025.1.12");
    }

    void sendInteger(String field, int value) throws IOException {
        _gen.writeNumberField(field, value);
    }

    void sendString(String field, String value) throws IOException {
        _gen.writeStringField(field, value);
    }

    <T> void sendArray(String field, Stream<T> source, Class<T> type) throws IOException {
        sendArray(_gen, field, source, type);
    }

    // typed generic method: uses ObjectWriter tailored to the element type
    private <T> int sendArray(JsonGenerator gen, String field, Stream<T> source, Class<T> type) throws IOException {
        gen.writeArrayFieldStart(field);
        ObjectWriter writer = mapper.writerFor(type);
        var it = source.iterator();
        int count = 0;
        while (it.hasNext()) {
            T item = it.next();
            writer.writeValue(gen, item); // uses custom serializer if registered
            if ((++count & 0x3FF) == 0) gen.flush();
        }
        gen.writeEndArray();
        gen.flush();
        return count;
    }

    Stream<Order> getOrders() {
        return IntStream.rangeClosed(0, 10000)
                .mapToObj(i -> new Order(i, "Order " + i, new Date()));
    }

    Stream<Payment> getPayments() {
        return IntStream.rangeClosed(0, 10000)
                .mapToObj(i -> new Payment(i, new BigDecimal("10.7" + i % 10), i % 2 == 0 ? "USD" : "EUR", new Date()));
    }

    // The objects we're sending through the wire
    record Order(int id, String description, Date date) {
    }

    record Payment(int id, BigDecimal amount, String currency, Date date) {
    }

}