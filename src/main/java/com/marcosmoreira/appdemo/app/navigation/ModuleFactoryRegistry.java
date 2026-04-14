package com.marcosmoreira.appdemo.app.navigation;

import com.marcosmoreira.appdemo.app.module.AppModule;
import com.marcosmoreira.appdemo.app.module.ModuleContext;
import com.marcosmoreira.appdemo.modules.accesorios.AccesoriosModule;
import com.marcosmoreira.appdemo.modules.caja.CajaModule;
import com.marcosmoreira.appdemo.modules.clientes.ClientesModule;
import com.marcosmoreira.appdemo.modules.compras.ComprasModule;
import com.marcosmoreira.appdemo.modules.configuracion.ConfiguracionModule;
import com.marcosmoreira.appdemo.modules.diagnostico.DiagnosticoModule;
import com.marcosmoreira.appdemo.modules.entrega.EntregaModule;
import com.marcosmoreira.appdemo.modules.enviostercero.EnviosTerceroModule;
import com.marcosmoreira.appdemo.modules.inicio.InicioModule;
import com.marcosmoreira.appdemo.modules.inventario.InventarioModule;
import com.marcosmoreira.appdemo.modules.notificaciones.NotificacionesModule;
import com.marcosmoreira.appdemo.modules.proveedores.ProveedoresModule;
import com.marcosmoreira.appdemo.modules.recepcion.RecepcionTecnicaModule;
import com.marcosmoreira.appdemo.modules.reparaciones.ReparacionesModule;
import com.marcosmoreira.appdemo.modules.repuestos.RepuestosModule;
import com.marcosmoreira.appdemo.modules.reportes.ReportesModule;
import com.marcosmoreira.appdemo.modules.placeholder.PlaceholderModule;
import com.marcosmoreira.appdemo.modules.usuariosroles.UsuariosRolesModule;
import com.marcosmoreira.appdemo.modules.ventarapida.VentaRapidaModule;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class ModuleFactoryRegistry {

    private final Map<ModuleId, Function<ModuleContext, AppModule>> factories = new EnumMap<>(ModuleId.class);

    public ModuleFactoryRegistry() {
        for (ModuleDescriptor descriptor : ModuleRegistry.all()) {
            register(descriptor.id(), context -> new PlaceholderModule(context, descriptor));
        }

        register(ModuleId.RECEPCION_TECNICA, context -> new RecepcionTecnicaModule(context, ModuleRegistry.get(ModuleId.RECEPCION_TECNICA)));
        register(ModuleId.DIAGNOSTICO, context -> new DiagnosticoModule(context, ModuleRegistry.get(ModuleId.DIAGNOSTICO)));
        register(ModuleId.REPARACIONES, context -> new ReparacionesModule(context, ModuleRegistry.get(ModuleId.REPARACIONES)));
        register(ModuleId.REPUESTOS, context -> new RepuestosModule(context, ModuleRegistry.get(ModuleId.REPUESTOS)));
        register(ModuleId.ENVIOS_A_TERCERO, context -> new EnviosTerceroModule(context, ModuleRegistry.get(ModuleId.ENVIOS_A_TERCERO)));
        register(ModuleId.ENTREGA, context -> new EntregaModule(context, ModuleRegistry.get(ModuleId.ENTREGA)));
        register(ModuleId.NOTIFICACIONES, context -> new NotificacionesModule(context, ModuleRegistry.get(ModuleId.NOTIFICACIONES)));

        register(ModuleId.INICIO, context -> new InicioModule(context, ModuleRegistry.get(ModuleId.INICIO)));
        register(ModuleId.CLIENTES, context -> new ClientesModule(context, ModuleRegistry.get(ModuleId.CLIENTES)));
        register(ModuleId.VENTA_RAPIDA, context -> new VentaRapidaModule(context, ModuleRegistry.get(ModuleId.VENTA_RAPIDA)));
        register(ModuleId.ACCESORIOS, context -> new AccesoriosModule(context, ModuleRegistry.get(ModuleId.ACCESORIOS)));
        register(ModuleId.INVENTARIO, context -> new InventarioModule(context, ModuleRegistry.get(ModuleId.INVENTARIO)));

        register(ModuleId.REPORTES, context -> new ReportesModule(context, ModuleRegistry.get(ModuleId.REPORTES)));
        register(ModuleId.USUARIOS_Y_ROLES, context -> new UsuariosRolesModule(context, ModuleRegistry.get(ModuleId.USUARIOS_Y_ROLES)));
        register(ModuleId.CONFIGURACION, context -> new ConfiguracionModule(context, ModuleRegistry.get(ModuleId.CONFIGURACION)));
        register(ModuleId.PROVEEDORES, context -> new ProveedoresModule(context, ModuleRegistry.get(ModuleId.PROVEEDORES)));
        register(ModuleId.COMPRAS, context -> new ComprasModule(context, ModuleRegistry.get(ModuleId.COMPRAS)));
        register(ModuleId.CAJA, context -> new CajaModule(context, ModuleRegistry.get(ModuleId.CAJA)));
    }

    public void register(ModuleId moduleId, Function<ModuleContext, AppModule> factory) {
        factories.put(moduleId, factory);
    }

    public AppModule create(ModuleContext context) {
        Function<ModuleContext, AppModule> factory = factories.get(context.descriptor().id());
        if (factory == null) {
            throw new IllegalStateException("No existe fabrica registrada para modulo: " + context.descriptor().id());
        }
        return factory.apply(context);
    }
}
