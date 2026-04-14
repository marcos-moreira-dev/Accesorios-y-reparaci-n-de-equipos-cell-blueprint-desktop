package com.marcosmoreira.appdemo.app.state;

import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ShellState {

    private final ObjectProperty<ModuleId> activeModuleId = new SimpleObjectProperty<>();
    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty subtitle = new SimpleStringProperty();
    private final StringProperty statusMessage = new SimpleStringProperty();
    private final StringProperty statusDetail = new SimpleStringProperty();
    private final BooleanProperty busy = new SimpleBooleanProperty(false);

    public ShellState(ModuleId initialModuleId) {
        setActiveModuleId(initialModuleId);
        setStatusMessage("Shell inicial listo.");
    }

    public ModuleId getActiveModuleId() {
        return activeModuleId.get();
    }

    public void setActiveModuleId(ModuleId moduleId) {
        activeModuleId.set(moduleId);
    }

    public ObjectProperty<ModuleId> activeModuleIdProperty() {
        return activeModuleId;
    }

    public String getTitle() {
        return title.get();
    }

    public void setTitle(String value) {
        title.set(value);
    }

    public StringProperty titleProperty() {
        return title;
    }

    public String getSubtitle() {
        return subtitle.get();
    }

    public void setSubtitle(String value) {
        subtitle.set(value);
    }

    public StringProperty subtitleProperty() {
        return subtitle;
    }

    public String getStatusMessage() {
        return statusMessage.get();
    }

    public void setStatusMessage(String value) {
        statusMessage.set(value);
    }

    public StringProperty statusMessageProperty() {
        return statusMessage;
    }

    public String getStatusDetail() {
        return statusDetail.get();
    }

    public void setStatusDetail(String value) {
        statusDetail.set(value);
    }

    public StringProperty statusDetailProperty() {
        return statusDetail;
    }

    public boolean isBusy() {
        return busy.get();
    }

    public void setBusy(boolean value) {
        busy.set(value);
    }

    public BooleanProperty busyProperty() {
        return busy;
    }
}
