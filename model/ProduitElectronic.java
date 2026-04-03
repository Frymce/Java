
package model;

public class ProduitElectronic extends Products {

    private int guarantee;

    public ProduitElectronic(String name, double price, int stock, int guarantee) {
        super(name, price, stock);
        this.guarantee = guarantee;
    }

    public int getGuarantee() {
        return guarantee;
    }

    public static int calculateTotalPrice(ProduitElectronic product, int quantity) {
        return (int) (product.getPrice() * 0.9);
    }

}
