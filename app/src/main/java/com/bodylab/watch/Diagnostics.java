package com.bodylab.watch;
final class Diagnostics {
    static String advice(int code) {
        switch(code) {
            case 0: return "Sensor reports success";
            case 4: return "Wrist contact lost. Move watch higher and secure the strap.";
            case 7: return "Upper electrode lost. Rest middle finger on upper button.";
            case 8: return "Lower electrode lost. Rest ring finger on lower button.";
            case 9: return "Both electrodes lost. Touch both buttons gently.";
            case 10: return "Loose wrist contact. Tighten strap comfortably.";
            case 11: return "Dry finger skin. Lightly moisturise fingertips, then retry.";
            case 13: return "Impedance out of range. Check posture and retry.";
            case 14: return "Hands touching. Separate hands and raise arms.";
            case 15: return "Frame contact. Touch only the electrode buttons.";
            case 17: return "Unstable impedance. Hold still and retry.";
            case 18: return "Unexpected estimate. Check profile values and retry.";
            default: return "Unrecognised sensor status. Record this code; do not assume success.";
        }
    }
    static boolean failure(int code) { return code==4||code==7||code==8||code==9||code==10||code==11||code==13||code==14||code==15||code==17||code==18; }
    static boolean valid(float fat, float muscle, float weight) { return Float.isFinite(fat)&&Float.isFinite(muscle)&&Float.isFinite(weight)&&weight>0&&fat>0&&fat<100&&muscle>0&&muscle<=weight; }
}
