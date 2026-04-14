package com.marcosmoreira.appdemo.app.support;

import com.marcosmoreira.appdemo.app.state.ShellState;
import com.marcosmoreira.appdemo.app.toast.ToastService;
import com.marcosmoreira.appdemo.app.toast.ToastType;

/**
 * Servicio para mostrar mensajes de estado en la barra inferior y como toast notifications.
 * Combina el estado persistente del shell con notificaciones visuales temporales.
 */
public class StatusBarService {

    private final ShellState shellState;
    private ToastService toastService;

    /**
     * Crea un servicio de barra de estado.
     *
     * @param shellState el estado del shell a actualizar
     */
    public StatusBarService(ShellState shellState) {
        this.shellState = shellState;
    }

    /**
     * Establece el servicio de toast para notificaciones visuales.
     *
     * @param toastService el servicio de toast
     */
    public void setToastService(ToastService toastService) {
        this.toastService = toastService;
    }

    /**
     * Muestra un mensaje en la barra de estado.
     *
     * @param message el mensaje a mostrar
     */
    public void showMessage(String message) {
        shellState.setStatusMessage(message);
    }

    /**
     * Muestra un detalle en la barra de estado.
     *
     * @param detail el detalle a mostrar
     */
    public void showDetail(String detail) {
        shellState.setStatusDetail(detail);
    }

    /**
     * Muestra un mensaje y detalle en la barra de estado, y opcionalmente un toast.
     *
     * @param message el mensaje principal
     * @param detail el detalle secundario
     */
    public void showMessage(String message, String detail) {
        shellState.setStatusMessage(message);
        shellState.setStatusDetail(detail);
        if (toastService != null) {
            toastService.info(message);
        }
    }

    /**
     * Muestra un mensaje de éxito en la barra de estado y como toast.
     *
     * @param message el mensaje a mostrar
     */
    public void showSuccess(String message) {
        shellState.setStatusMessage(message);
        if (toastService != null) {
            toastService.success(message);
        }
    }

    /**
     * Muestra un mensaje de advertencia en la barra de estado y como toast.
     *
     * @param message el mensaje a mostrar
     */
    public void showWarning(String message) {
        shellState.setStatusMessage(message);
        if (toastService != null) {
            toastService.warning(message);
        }
    }

    /**
     * Muestra un mensaje de error en la barra de estado y como toast.
     *
     * @param message el mensaje a mostrar
     */
    public void showError(String message) {
        shellState.setStatusMessage(message);
        if (toastService != null) {
            toastService.error(message);
        }
    }
}
