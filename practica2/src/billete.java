public class billete {
    private String tipo;
    private String material;
    public billete (String tipo, String material){
        this.material = material;
        this.tipo = tipo;
    }
    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public String getMaterial(){
        return material;
    }
    public void setMaterial(String material){
        this.material = material;
    }
}
