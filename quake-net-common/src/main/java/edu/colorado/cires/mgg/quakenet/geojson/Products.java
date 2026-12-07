package edu.colorado.cires.mgg.quakenet.geojson;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class Products {

  private List<Dyfi> dyfi = new ArrayList<>(0);

  @JsonProperty("impact-text")
  private List<ImpactText> impactText = new ArrayList<>(0);

  public List<Dyfi> getDyfi() {
    return dyfi;
  }

  public void setDyfi(List<Dyfi> dyfi) {
    this.dyfi = dyfi;
  }

  public List<ImpactText> getImpactText() {
    return impactText;
  }

  public void setImpactText(List<ImpactText> impactText) {
    this.impactText = impactText;
  }
}
