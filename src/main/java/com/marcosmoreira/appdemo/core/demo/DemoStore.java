package com.marcosmoreira.appdemo.core.demo;

import com.marcosmoreira.appdemo.domain.serviciotecnico.CasoTecnico;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DemoStore {

    private final Map<String, Integer> seededCounters = new LinkedHashMap<>();
    private final List<CasoTecnico> casosTecnicos = new ArrayList<>();
    private Instant seededAt;

    public void clear() {
        seededCounters.clear();
        casosTecnicos.clear();
        seededAt = null;
    }

    public void putCounter(String key, int value) {
        seededCounters.put(key, value);
    }

    public Map<String, Integer> getSeededCounters() {
        return Collections.unmodifiableMap(seededCounters);
    }

    public List<CasoTecnico> getCasosTecnicos() {
        return Collections.unmodifiableList(casosTecnicos);
    }

    public void replaceCasosTecnicos(List<CasoTecnico> casos) {
        casosTecnicos.clear();
        if (casos != null) {
            casosTecnicos.addAll(casos);
        }
    }

    public void addCasoTecnico(CasoTecnico casoTecnico) {
        casosTecnicos.add(casoTecnico);
        putCounter("casosTecnicos", casosTecnicos.size());
    }

    public Instant getSeededAt() {
        return seededAt;
    }

    public void markSeededNow() {
        seededAt = Instant.now();
    }
}
