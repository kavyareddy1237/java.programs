interface Operation{
	double add();
	double  sub();
}
class Addition implements  Operation {
	public  double add(double a,double b) {
		return a+b;
	}
		public  double sub(double a,double b) {
			return a-b;
	}
		public  double add() {
			return 0;
		}
			public  double sub() {
				return 0;
			}
}
