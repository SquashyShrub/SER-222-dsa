public interface TileMap {
    int getRows();
    int getColumns();

    Tile getTile(int row, int column);
    int countTiles(Tile tile);

    TileMap withTile(int row, int column, Tile tile);
    TileMap rotateClockwise();
    TileMap flipHorizontal();
    TileMap crop(int row, int column, int height, int width);
}
