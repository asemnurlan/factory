public class Client {
    private Donut get_donut;

    public Client(DonutFactory factory){
        get_donut=factory.createDonut();
    }

    public Donut getGet_donut(){
        return get_donut;
    }
}
