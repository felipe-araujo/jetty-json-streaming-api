package com.example.jetty.servlet;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;
import java.time.Instant;

public class PaymentSerializer extends StdSerializer<OrdersStreamingServlet.Payment> {

    public PaymentSerializer() {
        super(OrdersStreamingServlet.Payment.class);
    }

    @Override
    public void serialize(OrdersStreamingServlet.Payment value, JsonGenerator gen, SerializerProvider provider) throws IOException {
        gen.writeStartObject();

        gen.writeNumberField("id", value.id());
        gen.writeFieldName("amount");
        gen.writeNumber(value.amount()); // BigDecimal -> numeric value
        gen.writeStringField("currency", value.currency());

        String currencyName;
        switch (value.currency()) {
            case "USD" -> currencyName = "US Dollar";
            case "EUR" -> currencyName = "Euro";
            default -> currencyName = null;
        }
        if (currencyName != null) {
            gen.writeStringField("currencyName", currencyName);
        }

        // write date as ISO-8601 string
        gen.writeStringField("date", Instant.ofEpochMilli(value.date().getTime()).toString());

        gen.writeEndObject();
    }
}