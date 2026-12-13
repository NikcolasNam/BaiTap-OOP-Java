package BT;

public class WordCount {
		private String word;
		private int count;

		public WordCount(String word, int count) {
			this.word = word;
			this.count = count;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + word.hashCode();
			result = prime * result + count;
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			System.out.println("called.");
			if (obj == null || obj.getClass() != getClass())
				return false;
			else {
				WordCount c = (WordCount) obj;
				return this.word.equals(c.word);
			}
		}

		public int getCount() {
			return count;
		}

		public void setCount(int count) {
			this.count = count;
		}

		public String getWord() {
			return word;
		}

		@Override
		public String toString() {
			return this.word + "-" + this.count;
		}

		public void readAndCountWords(String string) {
			// TODO Auto-generated method stub

		}

		public String getUniqueWords() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getDistinctWords() {
			// TODO Auto-generated method stub
			return null;
		}

		public String exportWordCounts() {
			// TODO Auto-generated method stub
			return null;
		}

		public String filterWords(String string) {
			// TODO Auto-generated method stub
			return null;
		}

		public int compareTo(WordCount other) {
			return this.word.compareTo(other.word);
		}
	}

