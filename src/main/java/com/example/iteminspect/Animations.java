package com.example.iteminspect;

/**
 * Original keyframe animations. Each row:
 * { time 0..1, moveX, moveY, moveZ, rotX, rotY, rotZ }  (rotation in degrees)
 * Edit the numbers to make your own moves. First and last rows must be a rest pose
 * (all zeros, or whole turns of 360) so the item doesn't snap.
 */
public final class Animations {
    private Animations() {}

    public record Clip(float seconds, float[][] keys) {
        public float[] sample(float t) {
            int i = 0;
            while (i < keys.length - 2 && t > keys[i + 1][0]) i++;
            float[] a = keys[i], b = keys[i + 1];
            float f = Math.max(0f, Math.min(1f, (t - a[0]) / (b[0] - a[0])));
            f = f * f * (3f - 2f * f); // ease in and out
            float[] out = new float[6];
            for (int k = 0; k < 6; k++) {
                out[k] = a[k + 1] + (b[k + 1] - a[k + 1]) * f;
            }
            return out;
        }
    }

    private static float[] k(float t, float x, float y, float z, float rx, float ry, float rz) {
        return new float[] {t, x, y, z, rx, ry, rz};
    }

    private static float[] rest(float t) {
        return k(t, 0, 0, 0, 0, 0, 0);
    }

    // Raise, show both faces, twirl twice, settle
    public static final Clip BLADE_SPIN = new Clip(3.0f, new float[][] {
            rest(0),
            k(.18f, -.25f, .12f, -.05f, 10, 55, -15),
            k(.38f, -.28f, .14f, -.05f, 5, -50, 10),
            k(.50f, -.20f, .16f, 0, 0, 0, 25),
            k(.78f, -.15f, .18f, 0, 0, 0, -695),
            k(.86f, -.08f, .06f, 0, 8, 0, -730),
            k(1, 0, 0, 0, 0, 0, -720)});

    // Throw it up, it flips, catch with a small dip
    public static final Clip BLADE_TOSS = new Clip(2.4f, new float[][] {
            rest(0),
            k(.15f, -.10f, -.10f, 0, 20, 10, 0),
            k(.45f, -.25f, .45f, -.10f, -360, 25, 0),
            k(.68f, -.10f, .02f, 0, -720, 5, 0),
            k(.76f, -.03f, -.12f, 0, -700, 0, 8),
            k(1, 0, 0, 0, -720, 0, 0)});

    // Weigh it, roll it over, flip forward
    public static final Clip TOOL_FLIP = new Clip(2.8f, new float[][] {
            rest(0),
            k(.20f, -.22f, .12f, 0, -15, 40, -30),
            k(.40f, -.24f, .14f, 0, -10, -35, 30),
            k(.55f, -.18f, .08f, .05f, 30, 0, 0),
            k(.80f, -.18f, .22f, 0, -370, 0, 0),
            k(1, 0, 0, 0, -360, 0, 0)});

    // Turn sideways, look along it, tap
    public static final Clip RANGED_CHECK = new Clip(3.2f, new float[][] {
            rest(0),
            k(.20f, -.30f, .15f, -.05f, 5, 65, -20),
            k(.45f, -.34f, .17f, -.05f, -8, 75, -35),
            k(.65f, -.25f, .12f, 0, 0, -30, 40),
            k(.74f, -.25f, .06f, .05f, 15, -30, 40),
            k(.82f, -.22f, .12f, 0, 0, -20, 25),
            rest(1)});

    public static final Clip SNACK_FLIP = new Clip(1.8f, new float[][] {
            rest(0),
            k(.20f, -.20f, -.05f, 0, 0, 20, 10),
            k(.50f, -.25f, .40f, 0, 0, 200, 180),
            k(.75f, -.18f, -.02f, 0, 0, 360, 360),
            k(.85f, -.10f, -.08f, 0, 0, 360, 350),
            k(1, 0, 0, 0, 0, 360, 360)});

    public static final Clip BLOCK_TOSS = new Clip(2.2f, new float[][] {
            rest(0),
            k(.20f, -.25f, .05f, 0, 0, 90, 0),
            k(.50f, -.28f, .35f, 0, 180, 270, 0),
            k(.75f, -.18f, .03f, 0, 360, 360, 0),
            k(.84f, -.10f, -.08f, 0, 345, 360, 0),
            k(1, 0, 0, 0, 360, 360, 0)});

    // Everything else: present it to the camera and turn it around
    public static final Clip SHOWCASE = new Clip(2.8f, new float[][] {
            rest(0),
            k(.22f, -.30f, .15f, .05f, 0, 45, -10),
            k(.55f, -.32f, .17f, .05f, 8, -60, 10),
            k(.80f, -.20f, .10f, 0, 0, 20, 0),
            rest(1)});
}
