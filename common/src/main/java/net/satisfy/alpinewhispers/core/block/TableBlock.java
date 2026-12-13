package net.satisfy.alpinewhispers.core.block;

import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.satisfy.foundation.block.LineConnectingType;
import net.satisfy.foundation.util.ShapeUtil;

import java.util.EnumMap;
import java.util.Map;

public class TableBlock extends net.satisfy.foundation.block.TableBlock {
    private static final VoxelShape SINGLE = Shapes.or(
            Shapes.box(0.0625, 0, 0.75, 0.25, 0.8125, 0.9375),
            Shapes.box(0.75, 0, 0.0625, 0.9375, 0.8125, 0.25),
            Shapes.box(0.75, 0, 0.75, 0.9375, 0.8125, 0.9375),
            Shapes.box(0.0625, 0, 0.0625, 0.25, 0.8125, 0.25),
            Shapes.box(0, 0.8125, 0, 1, 1, 1));
    private static final VoxelShape RIGHT = Shapes.or(
            Shapes.box(0.75, 0, 0.0625, 0.9375, 0.8125, 0.25),
            Shapes.box(0.75, 0, 0.75, 0.9375, 0.8125, 0.9375),
            Shapes.box(0, 0.8125, 0, 1, 1, 1));
    private static final VoxelShape LEFT = Shapes.or(
            Shapes.box(0.0625, 0, 0.75, 0.25, 0.8125, 0.9375),
            Shapes.box(0.0625, 0, 0.0625, 0.25, 0.8125, 0.25),
            Shapes.box(0, 0.8125, 0, 1, 1, 1));
    private static final VoxelShape MIDDLE = Shapes.box(0, 0.8125, 0, 1, 1, 1);
    private static final Map<LineConnectingType, Map<Direction, VoxelShape>> SHAPES = Util.make(new EnumMap<>(LineConnectingType.class), map -> {
        for (LineConnectingType type : LineConnectingType.values()) {
            VoxelShape base = switch (type) {
                case MIDDLE -> MIDDLE;
                case LEFT -> LEFT;
                case RIGHT -> RIGHT;
                default -> SINGLE;
            };
            Map<Direction, VoxelShape> rotated = new EnumMap<>(Direction.class);
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                rotated.put(direction, ShapeUtil.rotateShape(Direction.NORTH, direction, base));
            }
            map.put(type, rotated);
        }
    });

    public TableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getTableShape(LineConnectingType type, Direction facing) {
        return SHAPES.get(type).get(facing);
    }
}
