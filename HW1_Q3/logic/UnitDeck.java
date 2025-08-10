package logic;

import java.util.ArrayList;

public class UnitDeck{
	private ArrayList<CardCounter> cardInDeck;
	private String deckName;
	
	public UnitDeck(String deckName) {
		this.setDeckName(deckName);
		cardInDeck = new ArrayList<CardCounter>();
	}
	
	public void setCardsInDeck(ArrayList<CardCounter> cardInDeck) {
		cardInDeck = new ArrayList<CardCounter>();
	}
	
	public ArrayList<CardCounter> getCardsInDeck(){
		return cardInDeck;
	}
	
	public void setDeckName(String deckName) {
		if(deckName.isBlank()) {
			this.deckName = "Untitled Deck";
		}
		else
		{
			this.deckName = deckName;
		}
	}
	
	public String getDeckName() {
		return deckName;
	}
	
	public void addCard(UnitCard newCard, int count) {
		CardCounter cardCounter = new CardCounter(newCard, count);
		
		if(count > 0) {
			for(CardCounter card : cardInDeck) {
				if(card.getCard() == newCard) {
					card.setCount(card.getCount() + count);
					return;
				}
			}
			
			cardInDeck.add(cardCounter);
		}
	}
	
	public void removeCard(UnitCard newCard, int count) {
		
		if(count > 0) {
			for(CardCounter card : cardInDeck) {
				if(card.getCard() == newCard) {
					if((card.getCount() - count) <= 0) {
						cardInDeck.remove(card);
						return;
					}
					else {
						card.setCount(card.getCount() - count);
						return; 
					}
				}
			}
		}
	}
	
	public int cardCount() {
		int totalCards = 0;
		for(CardCounter card : cardInDeck) {
			totalCards += card.getCount();
		}
		
		return totalCards;	
	}
	
	public boolean existsInDeck(UnitCard card) {
		for(CardCounter oldcard : cardInDeck) {
			if(oldcard.getCount() >= 1) {
				if(oldcard.getCard() == card) {
					return true;
				}
			}
			else {
				return false;
			}
		}
		
		return false;
	}
	
	public boolean equals(UnitDeck other) {
		if(other.getDeckName() == deckName) {
			return true;
		}
		return false;
	}
}