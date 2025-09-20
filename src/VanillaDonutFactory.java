public class VanillaDonutFactory implements DonutFactory{
    @Override
    public Donut createDonut(){
        return new VanillaDonut();
    }
}
