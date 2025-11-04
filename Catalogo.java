package ejercicio6;

import java.util.ArrayList;
import java.util.Collections;

public class Catalogo {
    private ArrayList<Dispositivo> dispositivos;

    public Catalogo() {
        dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(Dispositivo d) {
        dispositivos.add(d);
    }

    public ArrayList<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public Dispositivo buscarPorId(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    public ArrayList<Dispositivo> buscarPorNombre(String nombre) {
        ArrayList<Dispositivo> resultados = new ArrayList<>();
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(d);
            }
        }
        return resultados;
    }

    public void ordenarPorConsumo() {
        Collections.sort(dispositivos);
    }

    public int getTotalDispositivos() {
        return dispositivos.size();
    }

    public void inicializarCatalogo() {
        dispositivos.add(new SensorSuelo("SS-001", "Sensor pH Avanzado", "AgriTech", 5.5, "Parcela A - Sector Norte", "Arcilloso"));
        dispositivos.add(new SensorHumedad("SH-001", "Monitor Humedad Pro", "SoilMaster", 8.0, "Invernadero 1", 30));
        dispositivos.add(new SensorTemperatura("ST-001", "TempSense 3000", "WeatherTech", 6.5, "Zona Norte - Exterior", true));
        dispositivos.add(new EstacionMeteorologica("EM-001", "Estación Central WeatherPro", "MeteoSystems", 45.0, "Torre Central"));
        dispositivos.add(new DroneRiego("DR-001", "AquaDrone X500", "SkyAgro", 120.0, "Hangar Principal", 15.0, 45.0, 50.0));
        dispositivos.add(new DroneMonitoreo("DM-001", "VisionDrone Pro", "AeroVision", 95.0, "Hangar Secundario", 20.0, 60.0, 48));
        dispositivos.add(new ValvulaInteligente("VI-001", "SmartValve 2000", "HydroControl", 25.0, "Invernadero 1 - Sector A", 80.0, "Tomate", 3));
        dispositivos.add(new ValvulaInteligente("VI-002", "SmartValve 2000", "HydroControl", 25.0, "Campo Abierto - Parcela B", 100.0, "Maíz", 4));
        dispositivos.add(new AspersorAutomatico("AS-001", "MultiSpray 360", "IrrigationPro", 75.0, "Zona Sur - Campo Principal", 150.0, 25.0, 12));
        dispositivos.add(new CamaraMultiespectral("CM-001", "SpectraCam NDVI", "CropVision", 35.0, "Torre de Monitoreo", 5, "NDVI"));
        dispositivos.add(new SensorSuelo("SS-002", "Sensor Conductividad", "AgriTech", 6.0, "Parcela B - Sector Sur", "Franco-arenoso"));
    }
}
