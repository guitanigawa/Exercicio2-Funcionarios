void main() {
    Estagiario estag_1 = new Estagiario("Marcelo", 12332, 500);

    System.out.println(estag_1.get_nome());
    System.out.println(estag_1.calcularSalarioAnual());

    estag_1.set_bolsa(700);

    System.out.println(estag_1.calcularSalarioAnual());
}
