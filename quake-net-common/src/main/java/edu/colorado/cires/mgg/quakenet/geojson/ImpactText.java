package edu.colorado.cires.mgg.quakenet.geojson;

import java.util.Map;

public record ImpactText(Map<String, ImpactTextContent> contents, String code) {}
