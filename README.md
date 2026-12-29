# Immutable Tile Map ADT

**DSA Field Manual | Chapter 1 — Data Abstraction**

Difficulty: Beginner–Intermediate

## Objective

Design and implement an immutable Abstract Data Type (ADT)
representing a two-dimensional tile map for a grid-based game.

The implementation must support tile retrieval, modification,
and geometric transformations without modifying existing maps.

## Learning Objectives

- Abstract Data Types
- Encapsulation
- Interfaces
- Reference semantics
- Defensive copying
- Immutability
- Value-based equality
- Exception handling
- Algorithmic analysis

## Project Structure

```text
ImmutableTileMapADT/
├── src/
│   ├── Main.java
    ├── Tile.java
│   ├── TileMap.java
│   ├── ImmutableTileMap.java
│   └── ImmutableTileMapTest.java
├── README.md
```

## Instructions

1. Review the Data Abstraction chapter of the DSA Field Manual.
2. Review the provided Tile enumeration and TileMap interface.
3. Implement all methods in ImmutableTileMap.java.
4. Run the provided acceptance tests.
5. Correct any implementation errors.
6. Determine and justify the time and space complexity of
   each method.

## Implementation Requirements

- The map must be immutable.
- All internal fields must be private and final.
- Mutable input arrays must be defensively copied.
- Maps must be rectangular and have positive dimensions.
- Null rows and tiles are prohibited.
- Coordinates are zero-indexed.
- Transformation methods must return new map objects.
- Implement equals(), hashCode(), and toString().

## Exception Handling

Throw IllegalArgumentException for invalid map construction,
null tile arguments, and nonpositive crop dimensions.

Throw IndexOutOfBoundsException for invalid coordinates
or crops extending beyond the map boundaries.

## Running the Tests

A Java Development Kit (JDK) is required.

From the exercise directory, execute:

```bash
javac -d out src/*.java tests/*.java
java -cp out ImmutableTileMapTest
```

The starter implementation intentionally contains unfinished
methods. Tests are expected to fail until these methods
are implemented.

## Completion Criteria

- [ ] All acceptance tests pass.
- [ ] Immutability is maintained.
- [ ] Exception handling satisfies the specification.
- [ ] toString() produces a readable map representation.
- [ ] Time and space complexities are documented.
- [ ] The implementation can be independently explained.

## Bonus Challenges

- Implement counterclockwise rotation.
- Implement vertical flipping.
- Implement a method to replace all occurrences of a tile.
- Implement map resizing.

---

Authored by Josh Crandall
