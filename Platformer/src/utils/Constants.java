package utils;

public class Constants {
	
	public static class PlayerAnimation {
		
		public static final int IDLE = 0;
		public static final int RUN = 1;
		public static final int JUMP = 2;
		public static final int FALL = 3;
		public static final int GROUND = 4;
		public static final int HIT = 5;
		public static final int ATTACK = 6;
		public static final int ATTACK_JUMP_1 = 7;
		public static final int ATTACK_JUMP_2 = 8;
		
		public static int getNumOfPics (int playerAction) {
			switch(playerAction) {
			case IDLE:
				return 5;
			case RUN:
				return 6;
			case JUMP:
			case ATTACK:
			case ATTACK_JUMP_1:
			case ATTACK_JUMP_2:
				return 3;
			case HIT:
				return 4;
			case GROUND:
				return 2;
			case FALL:
			default:
				return 1;
			}
		}
		
	}
	
}

