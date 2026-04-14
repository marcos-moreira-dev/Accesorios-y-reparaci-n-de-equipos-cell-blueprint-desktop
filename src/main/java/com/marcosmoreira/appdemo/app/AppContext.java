package com.marcosmoreira.appdemo.app;

import com.marcosmoreira.appdemo.app.navigation.ModuleFactoryRegistry;
import com.marcosmoreira.appdemo.app.navigation.ModuleId;
import com.marcosmoreira.appdemo.app.navigation.NavigationService;
import com.marcosmoreira.appdemo.app.session.DemoSession;
import com.marcosmoreira.appdemo.app.state.ModuleStateRegistry;
import com.marcosmoreira.appdemo.app.state.ShellState;
import com.marcosmoreira.appdemo.app.support.DemoResetOrchestrator;
import com.marcosmoreira.appdemo.app.support.DialogService;
import com.marcosmoreira.appdemo.app.support.StatusBarService;
import com.marcosmoreira.appdemo.app.toast.ToastService;
import com.marcosmoreira.appdemo.core.demo.DemoDataInitializer;
import com.marcosmoreira.appdemo.core.demo.DemoResetService;
import com.marcosmoreira.appdemo.core.demo.DemoStore;

/**
 * Contexto global de la aplicación que agrupa todos los servicios y estado compartido.
 * Se inicializa una sola vez al arrancar la app y se accede vía {@link App#getContext()}.
 */
public final class AppContext {

    private final DemoStore demoStore;
    private final DemoResetService demoResetService;
    private final DemoSession demoSession;
    private final ShellState shellState;
    private final ModuleStateRegistry moduleStateRegistry;
    private final ModuleFactoryRegistry moduleFactoryRegistry;
    private final NavigationService navigationService;
    private final StatusBarService statusBarService;
    private final DialogService dialogService;
    private final DemoResetOrchestrator demoResetOrchestrator;
    private ToastService toastService;

    private AppContext(
            DemoStore demoStore,
            DemoResetService demoResetService,
            DemoSession demoSession,
            ShellState shellState,
            ModuleStateRegistry moduleStateRegistry,
            ModuleFactoryRegistry moduleFactoryRegistry,
            NavigationService navigationService,
            StatusBarService statusBarService,
            DialogService dialogService,
            DemoResetOrchestrator demoResetOrchestrator
    ) {
        this.demoStore = demoStore;
        this.demoResetService = demoResetService;
        this.demoSession = demoSession;
        this.shellState = shellState;
        this.moduleStateRegistry = moduleStateRegistry;
        this.moduleFactoryRegistry = moduleFactoryRegistry;
        this.navigationService = navigationService;
        this.statusBarService = statusBarService;
        this.dialogService = dialogService;
        this.demoResetOrchestrator = demoResetOrchestrator;
    }

    /**
     * Inicializa el contexto con todos los servicios base.
     *
     * @return contexto listo para usar
     */
    public static AppContext bootstrap() {
        DemoStore store = new DemoStore();
        DemoDataInitializer initializer = new DemoDataInitializer();
        initializer.initialize(store);

        DemoResetService resetService = new DemoResetService(store, initializer);
        DemoSession session = DemoSession.defaultSession();
        ShellState shellState = new ShellState(ModuleId.INICIO);
        ModuleStateRegistry moduleStateRegistry = new ModuleStateRegistry();
        ModuleFactoryRegistry moduleFactoryRegistry = new ModuleFactoryRegistry();
        NavigationService navigationService = new NavigationService();
        StatusBarService statusBarService = new StatusBarService(shellState);
        DialogService dialogService = new DialogService();
        DemoResetOrchestrator resetOrchestrator = new DemoResetOrchestrator(
                resetService,
                moduleStateRegistry,
                shellState,
                statusBarService,
                ModuleId.INICIO
        );

        return new AppContext(
                store,
                resetService,
                session,
                shellState,
                moduleStateRegistry,
                moduleFactoryRegistry,
                navigationService,
                statusBarService,
                dialogService,
                resetOrchestrator
        );
    }

    /**
     * Establece el servicio de toast notifications después de que se cree la escena.
     *
     * @param toastService el servicio de toast a usar
     */
    public void setToastService(ToastService toastService) {
        this.toastService = toastService;
    }

    public DemoStore demoStore() {
        return demoStore;
    }

    public DemoResetService demoResetService() {
        return demoResetService;
    }

    public DemoSession demoSession() {
        return demoSession;
    }

    public ShellState shellState() {
        return shellState;
    }

    public ModuleStateRegistry moduleStateRegistry() {
        return moduleStateRegistry;
    }

    public ModuleFactoryRegistry moduleFactoryRegistry() {
        return moduleFactoryRegistry;
    }

    public NavigationService navigationService() {
        return navigationService;
    }

    public StatusBarService statusBarService() {
        return statusBarService;
    }

    public DialogService dialogService() {
        return dialogService;
    }

    public DemoResetOrchestrator demoResetOrchestrator() {
        return demoResetOrchestrator;
    }

    /**
     * Obtiene el servicio de toast si está disponible.
     *
     * @return el servicio de toast, o null si no se ha inicializado
     */
    public ToastService toastService() {
        return toastService;
    }
}
