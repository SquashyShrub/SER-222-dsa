public class ImmutableTileMapTest {

    private static final Tile F = Tile.FLOOR;
    private static final Tile W = Tile.WALL;
    private static final Tile S = Tile.SPAWN;
    private static final Tile T = Tile.TREASURE;

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        test("Dimensions", () -> {
            TileMap map = sampleMap();
            check(map.getRows() == 2);
            check(map.getColumns() == 3);
        });

        test("Tile retrieval", () -> {
            TileMap map = sampleMap();
            check(map.getTile(0, 0) == F);
            check(map.getTile(1, 2) == T);
        });

        test("Defensive copying", () -> {
            Tile[][] input = {{F, W}, {S, T}};
            TileMap map = new ImmutableTileMap(input);

            input[0][0] = T;
            input[1] = new Tile[]{F, F};

            checkMap(map, new Tile[][]{{F, W}, {S, T}});
        });

        test("Tile counting", () -> {
            TileMap map = sampleMap();
            check(map.countTiles(F) == 3);
            check(map.countTiles(W) == 1);
            check(map.countTiles(S) == 1);
            check(map.countTiles(T) == 1);
        });

        test("Tile replacement", () -> {
            TileMap original = sampleMap();
            TileMap modified = original.withTile(0, 0, T);

            check(modified.getTile(0, 0) == T);
            check(original.getTile(0, 0) == F);
            check(original != modified);
        });

        test("Clockwise rotation", () -> {
            TileMap original = sampleMap();

            checkMap(original.rotateClockwise(), new Tile[][]{
                    {S, F},
                    {F, W},
                    {T, F}
            });

            checkMap(original, new Tile[][]{
                    {F, W, F},
                    {S, F, T}
            });
        });

        test("Four rotations", () -> {
            TileMap original = sampleMap();
            TileMap rotated = original;

            for (int i = 0; i < 4; i++)
                rotated = rotated.rotateClockwise();

            check(original.equals(rotated));
        });

        test("Horizontal flip", () -> {
            TileMap original = sampleMap();

            checkMap(original.flipHorizontal(), new Tile[][]{
                    {F, W, F},
                    {T, F, S}
            });
        });

        test("Two horizontal flips", () -> {
            TileMap original = sampleMap();

            check(original.equals(
                    original.flipHorizontal().flipHorizontal()
            ));
        });

        test("Crop", () -> {
            TileMap original = sampleMap();

            checkMap(original.crop(0, 1, 2, 2), new Tile[][]{
                    {W, F},
                    {F, T}
            });

            checkMap(original, new Tile[][]{
                    {F, W, F},
                    {S, F, T}
            });
        });

        test("Equality", () -> {
            TileMap a = sampleMap();
            TileMap b = sampleMap();

            check(a != b);
            check(a.equals(a));
            check(a.equals(b));
            check(b.equals(a));
            check(!a.equals(null));
            check(!a.equals("TileMap"));
            check(!a.equals(a.withTile(0, 0, T)));
        });

        test("Hash code contract", () -> {
            TileMap a = sampleMap();
            TileMap b = sampleMap();

            check(a.equals(b));
            check(a.hashCode() == b.hashCode());
        });

        test("Invalid constructor arguments", () -> {
            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(null));

            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(new Tile[][]{}));

            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(new Tile[][]{{}}));

            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(new Tile[][]{{F}, {F, W}}));

            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(new Tile[][]{{null}}));

            expectException(IllegalArgumentException.class,
                    () -> new ImmutableTileMap(new Tile[][]{null}));
        });

        test("Invalid tile arguments", () -> {
            TileMap map = sampleMap();

            expectException(IllegalArgumentException.class,
                    () -> map.withTile(0, 0, null));

            expectException(IllegalArgumentException.class,
                    () -> map.countTiles(null));
        });

        test("Invalid coordinates", () -> {
            TileMap map = sampleMap();

            expectException(IndexOutOfBoundsException.class,
                    () -> map.getTile(-1, 0));

            expectException(IndexOutOfBoundsException.class,
                    () -> map.getTile(2, 0));

            expectException(IndexOutOfBoundsException.class,
                    () -> map.withTile(0, 3, F));
        });

        test("Invalid crop dimensions", () -> {
            TileMap map = sampleMap();

            expectException(IllegalArgumentException.class,
                    () -> map.crop(0, 0, 0, 2));

            expectException(IndexOutOfBoundsException.class,
                    () -> map.crop(0, 0, 3, 3));
        });

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0)
            System.exit(1);
    }

    private static TileMap sampleMap() {
        return new ImmutableTileMap(new Tile[][]{
                {F, W, F},
                {S, F, T}
        });
    }

    private static void checkMap(TileMap map, Tile[][] expected) {
        check(map.getRows() == expected.length);
        check(map.getColumns() == expected[0].length);

        for (int r = 0; r < expected.length; r++)
            for (int c = 0; c < expected[r].length; c++)
                check(map.getTile(r, c) == expected[r][c]);
    }

    private static void check(boolean condition) {
        if (!condition)
            throw new AssertionError("Condition not satisfied");
    }

    private static void test(String name, Runnable action) {
        try {
            action.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (RuntimeException | AssertionError e) {
            failed++;
            System.out.println("[FAIL] " + name + ": " + e);
        }
    }

    private static void expectException(
            Class<? extends RuntimeException> expected,
            Runnable action) {

        try {
            action.run();
        } catch (RuntimeException e) {
            if (expected.isInstance(e))
                return;

            throw new AssertionError("Unexpected exception", e);
        }

        throw new AssertionError("Expected " + expected.getSimpleName());
    }
}
