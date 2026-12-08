package edu.colorado.cires.mgg.quakenet.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

public class DoubleSerializer extends StdSerializer<Double> {

  public DoubleSerializer() {
    this(null);
  }

  public DoubleSerializer(Class<Double> t) {
    super(t);
  }

  @Override
  public void serialize(Double value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
    if (value == null) {
      gen.writeNull();
    } else {
      DecimalFormat format = new DecimalFormat("0.#################", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
      gen.writeNumber(format.format(value));
    }
  }
}
