package by.sergey.belyakov;

public class MyStringBuilder {

	private char[] value;
	private static final int DEFAULT_CAPACITY = 16;
	private final HistorySnapshot historySnapshot = new HistorySnapshot();
	private int length;

	public HistorySnapshot getHistorySnapshot() {
		return historySnapshot;
	}

	public MyStringBuilder() {
		value = new char[DEFAULT_CAPACITY];
	}

	public MyStringBuilder(int capacity) {
		value = new char[capacity];
	}

	public MyStringBuilder(String str) {
		if (str.isEmpty()) {
			value = new char[DEFAULT_CAPACITY];
			historySnapshot.add(new Snapshot(toString()));
		} else {
			int lengthNew = str.length();
			int capacity = Math.max(lengthNew, DEFAULT_CAPACITY);
			value = new char[capacity];
			for (int i = 0; i < lengthNew; i++) {
				value[i] = str.charAt(i);
			}
			length = lengthNew;

			historySnapshot.add(new Snapshot(toString()));
		}
	}

	public int length() {
		return length;
	}

	public int capacity() {
		return value.length;
	}

	public MyStringBuilder append(String str) {

		if (str.isEmpty()) {
			historySnapshot.add(new Snapshot(toString()));
			return this;
		}

		int strLength = str.length();
		int newLength = length + strLength;

		if (newLength > value.length) {
			ensureCapacity(newLength);
		}

		for (int i = 0; i < str.length(); i++) {
			value[length + i] = str.charAt(i);
		}

		historySnapshot.add(new Snapshot(toString()));
		length += str.length();

		return this;
	}

	public String toString() {
		return new String(value, 0, length);
	}

	public MyStringBuilder undo() {
		Snapshot snapshot = historySnapshot.pop();
		if (snapshot != null) {
			String text = snapshot.getText();

			length = text.length();
			ensureCapacity(length);
			for (int i = 0; i < length; i++) {
				value[i] = text.charAt(i);
			}
		}
		return this;
	}

	private void ensureCapacity(int minCapacity) {

		int newCapacity = Math.max(minCapacity, value.length * 2);
		char[] newValue = new char[newCapacity];
		System.arraycopy(value, 0, newValue, 0, length);
		value = newValue;
	}
}
