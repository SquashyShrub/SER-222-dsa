public final class ImmutableTileMap  implements TileMap {

    public ImmutableTileMap(Tile[][] tiles) {

    }

    @Override
    public int getRows() {
        return 0;
    }

    @Override
    public int getColumns() {
        return 0;
    }

    @Override
    public Tile getTile(int row, int column) {
        return null;
    }

    @Override
    public int countTiles(Tile tile) {
        return 0;
    }

    @Override
    public TileMap withTile(int row, int column, Tile tile) {
        return null;
    }

    @Override
    public TileMap rotateClockwise() {
        return null;
    }

    @Override
    public TileMap flipHorizontal() {
        return null;
    }

    @Override
    public TileMap crop(int row, int column, int height, int width) {
        return null;
    }
}
