// pytje 4. Shkruani nj¨e aplikacion, TestDealer, i cili krijon 4 lojtar¨e dhe nj¨e objekt shp¨erndar¨es kartash, i cili
//pastaj secilit nga lojtar¨et i ndan nga 5 karta.
public class TestDealer {
	public static void main(String[] args) {
		Dealer dealer = new Dealer();
		CardPlayerBehavior[] cp = new CardPlayerBehavior[4];
		for (int i = 0; i < cp.length; i++) {
			cp[i] = new HumanPlayer(5);
			dealer.dealTo(cp[i], 5);
		}
	
	
	//pytje 5. Modifikoni aplikacionin nga detyra paraprake ashtu q¨e n¨e dritaren komanduese t¨e afishohet dora (kartat
///t¨e cilat mban) e secilit nga lojtar¨et.
	
		// ... nj¨esoj sikur m¨e par¨e
		for (int i = 0; i < cp.length; i++) {
			Card[] hand = cp[i].showCards();
			System.out.println("Dora e lojtarit " + (i + 1));
			for (int j = 0; j < hand.length; j++) {
				System.out.println(hand[j].suitOf() + " " + hand[j].countOf());
			
		}
	}
}
	}