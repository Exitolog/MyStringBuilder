package by.sergey.belyakov;

import java.util.ArrayList;
import java.util.List;

public class HistorySnapshot {

	private final List<Snapshot> states = new ArrayList<>();

	public void add(Snapshot state) {
		states.add(state);
	}

	public Snapshot pop() {

		if (states.isEmpty()) {
			return null;
		}

		Snapshot last = states.getLast();
		states.removeLast();
		return last;
	}

	public int size() {
		return states.size();
	}
}
