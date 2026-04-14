package com.marcosmoreira.appdemo.app.state;

import java.util.HashMap;
import java.util.Map;

public class ModuleState {

    private String activeSubmoduleId;
    private int pageIndex;
    private String selectedItemId;
    private final Map<String, String> filters = new HashMap<>();
    private final Map<String, String> metadata = new HashMap<>();

    public String getActiveSubmoduleId() {
        return activeSubmoduleId;
    }

    public void setActiveSubmoduleId(String activeSubmoduleId) {
        this.activeSubmoduleId = activeSubmoduleId;
    }

    public int getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(int pageIndex) {
        this.pageIndex = Math.max(0, pageIndex);
    }

    public String getSelectedItemId() {
        return selectedItemId;
    }

    public void setSelectedItemId(String selectedItemId) {
        this.selectedItemId = selectedItemId;
    }

    public Map<String, String> getFilters() {
        return filters;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public void reset() {
        activeSubmoduleId = null;
        pageIndex = 0;
        selectedItemId = null;
        filters.clear();
        metadata.clear();
    }
}
