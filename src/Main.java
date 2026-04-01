public class Main {
    public static Espacio crearLaboratorio(String nombreSala) {
        Espacio laboratorio = new Espacio(nombreSala);
        laboratorio.aniadir(new AparatoElectrico(0.5, 8.0));
        laboratorio.aniadir(new AparatoElectrico(2.0, 24.0));
        laboratorio.aniadir(new AparatoElectrico(0.1, 8.0));
        return laboratorio;
    }

    public static void main(String[] args) {
        AparatoElectrico pc = new AparatoElectrico(0.5, 8.0);
        AparatoElectrico servidor = new AparatoElectrico(2.0, 24.0);
        AparatoElectrico impresora = new AparatoElectrico(0.1, 8.0);

        Espacio sala1 = crearLaboratorio("Laboratorio Ciencias");
        Espacio sala2 = crearLaboratorio("Laboratorio Informatica");
        Espacio sala3 = crearLaboratorio("Laboratorio Fisica");
        Espacio sala4 = crearLaboratorio("Laboratorio Electronica");

        Espacio campus = new Espacio("Campus");
        Espacio edificioNorte = new Espacio("Edificio Norte");
        Espacio edificioSur = new Espacio("Edificio Sur");
        Espacio edificioCentral = new Espacio("Edificio Central");

        campus.aniadir(edificioNorte);
        campus.aniadir(edificioSur);
        campus.aniadir(edificioCentral);

        edificioNorte.aniadir(sala1);
        edificioSur.aniadir(sala2);
        edificioCentral.aniadir(sala3);
        edificioCentral.aniadir(sala4);

        for (int i = 0; i < 10; i++) {
            sala2.aniadir(new AparatoElectrico(0.5, 8.0));
            sala2.aniadir(new AparatoElectrico(2.0, 24.0));
            sala2.aniadir(new AparatoElectrico(0.1, 8.0));
        }

        // --- REPORTE DE GASTOS POR TERMINAL ---
        System.out.println("========== REPORTE DE GASTO ENERGÉTICO ==========");

        System.out.println("\n1. Gasto de elementos individuales:");
        System.out.println("- Un Servidor consume: " + servidor.calcularGasto());
        System.out.println("- El PC estándar consume: " + pc.calcularGasto());
        System.out.println("- Una impresora consume: " + impresora.calcularGasto());

        System.out.println("\n2. Gasto por Laboratorios (Salas):");
        System.out.println("- Laboratorio de Ciencias (Estándar): " + sala1.calcularGasto());
        System.out.println("- Laboratorio de Informática (Alta demanda): " + sala2.calcularGasto());
        System.out.println("- Laboratorio de Fisica (Estándar): " + sala3.calcularGasto());
        System.out.println("- Laboratorio de Electronica (Estándar): " + sala4.calcularGasto());

        System.out.println("\n3. Gasto por Edificios:");
        // El Edificio Sur solo tiene el Lab de Informática, su gasto debería ser igual
        // a sala2
        System.out.println("- Edificio Sur: " + edificioSur.calcularGasto());
        // El Central tiene Física y Electrónica (2 salas estándar)
        System.out.println("- Edificio Central: " + edificioCentral.calcularGasto());
        System.out.println("- Edificio Norte: " + edificioNorte.calcularGasto());

        System.out.println("\n=================================================");
        System.out.println("-> GASTO TOTAL DEL CAMPUS: " + campus.calcularGasto());
        System.out.println("=================================================");

    }
}
