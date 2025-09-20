public class Main {
    public static void main(String[] args) {
        DonutFactory chocoDonut = new ChocoDonutFactory();
        Client choco_donut_client=new Client(chocoDonut);
        Donut choco_donut= choco_donut_client.getGet_donut();
        choco_donut.printDonut();
    }
}