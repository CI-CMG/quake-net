package edu.colorado.cires.mgg.quakenet.geojson;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

class ProductsTest {

  private final ObjectMapper mapper = new ObjectMapper();

  @Test
  void parsesImpactText() {
    Products products = mapper.readValue("""
      { "impact-text": [{"code": "1", "contents": {"0": {"bytes": "impact-text-1"}}}, {"code": "2", "contents": {"0": {"bytes": "impact-text-2"}}}] }
      """, Products.class);

    List<ImpactText> impactText = products.getImpactText();
    assertNotNull(impactText);
    assertEquals(2, impactText.size());

    ImpactText first = impactText.getFirst();
    assertNotNull(first);
    assertEquals("1", first.code());
    assertEquals("impact-text-1", first.contents().get("0").bytes());
    ImpactText last = impactText.getLast();
    assertNotNull(last);
    assertEquals("2", last.code());
    assertEquals("impact-text-2", last.contents().get("0").bytes());
  }

}