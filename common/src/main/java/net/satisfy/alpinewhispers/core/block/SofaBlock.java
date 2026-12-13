package net.satisfy.alpinewhispers.core.block;

import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.satisfy.foundation.block.LineConnectingType;
import net.satisfy.foundation.util.ShapeUtil;

import java.util.EnumMap;
import java.util.Map;

public class SofaBlock extends net.satisfy.foundation.block.SofaBlock {
    private static final VoxelShape SINGLE = Shapes.or(
            Shapes.box(0, 0.4375, 0.75, 1, 1, 1),
            Shapes.box(0.8125, 0.375, 0.003125, 1.0625, 0.75, 0.99375),
            Shapes.box(-0.0625, 0.375, 0.003125, 0.1875, 0.75, 0.99375),
            Shapes.box(0, 0.125, 0, 1, 0.4375, 1),
            Shapes.box(0.8125, 0, 0.0625, 0.9375, 0.125, 0.1875),
            Shapes.box(0.0625, 0, 0.0625, 0.1875, 0.125, 0.1875),
            Shapes.box(0.8125, 0, 0.8125, 0.9375, 0.125, 0.9375),
            Shapes.box(0.0625, 0, 0.8125, 0.1875, 0.125, 0.9375));
    private static final VoxelShape MIDDLE = Shapes.or(
            Shapes.box(0, 0.4375, 0.75, 1, 1, 1),
            Shapes.box(0, 0.125, 0, 1, 0.4375, 1));
    private static final VoxelShape LEFT = Shapes.or(
            Shapes.box(0.125, 0.4375, 0.75, 1, 1, 1),
            Shapes.box(0.0625, 0.375, 0, 0.3125, 0.75, 1),
            Shapes.box(0.125, 0.125, 0, 1, 0.4375, 1),
            Shapes.box(0.1875, 0, 0.0625, 0.3125, 0.125, 0.1875),
            Shapes.box(0.1875, 0, 0.8125, 0.3125, 0.125, 0.9375));
    private static final VoxelShape RIGHT = Shapes.or(
            Shapes.box(0, 0.4375, 0.75, 0.875, 1, 1),
            Shapes.box(0.6875, 0.375, 0, 0.9375, 0.75, 1),
            Shapes.box(0, 0.125, 0, 0.875, 0.4375, 1),
            Shapes.box(0.6875, 0, 0.0625, 0.8125, 0.125, 0.1875),
            Shapes.box(0.6875, 0, 0.8125, 0.8125, 0.125, 0.9375));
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

    public SofaBlock(Properties properties) {
        super(properties, -0.3);
    }

    @Override
    protected VoxelShape getSofaShape(LineConnectingType type, Direction facing) {
        return SHAPES.get(type).get(facing);
    }
}
