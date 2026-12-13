package net.satisfy.alpinewhispers.core.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.satisfy.foundation.util.ShapeUtil;

import java.util.EnumMap;
import java.util.Map;

public class SinkBlock extends net.satisfy.foundation.block.SinkBlock {
    private static final Layout LAYOUT = new Layout(2, 14, 3, 13, 12, 1.25F, 8, 0.32F, 11.5F);
    private static final VoxelShape TOP = Shapes.or(
            Shapes.box(0.4375, 0, 0.875, 0.5625, 0.1875, 1),
            Shapes.box(0.4375, 0.0625, 0.6875, 0.5625, 0.1875, 0.875),
            Shapes.box(0.25, 0, 0.8125, 0.375, 0.0625, 0.9375),
            Shapes.box(0.625, 0, 0.8125, 0.75, 0.0625, 0.9375));
    private static final VoxelShape BOTTOM = Shapes.or(
            Shapes.box(0, 0, 0.125, 1, 0.75, 1),
            Shapes.box(0, 0.75, 0, 1, 1, 1));
    private static final VoxelShape BOTTOM_WITH_LEGS = Shapes.or(
            Shapes.box(0, 0.125, 0.125, 1, 0.75, 1),
            Shapes.box(0, 0.75, 0, 1, 1, 1),
            Shapes.box(0, 0, 0.125, 0.1875, 0.125, 0.3125),
            Shapes.box(0, 0, 0.8125, 0.1875, 0.125, 1),
            Shapes.box(0.8125, 0, 0.8125, 1, 0.125, 1),
            Shapes.box(0.8125, 0, 0.125, 1, 0.125, 0.3125));
    private static final Map<Direction, VoxelShape> TOP_SHAPES = rotated(TOP);
    private static final Map<Direction, VoxelShape> BOTTOM_SHAPES = rotated(BOTTOM);
    private static final Map<Direction, VoxelShape> BOTTOM_WITH_LEGS_SHAPES = rotated(BOTTOM_WITH_LEGS);

    private final boolean hasLegs;

    public SinkBlock(Properties settings, boolean hasLegs) {
        super(settings, LAYOUT);
        this.hasLegs = hasLegs;
    }

    private static Map<Direction, VoxelShape> rotated(VoxelShape north) {
        Map<Direction, VoxelShape> shapes = new EnumMap<>(Direction.class);
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            shapes.put(direction, ShapeUtil.rotateShape(Direction.NORTH, direction, north));
        }
        return shapes;
    }

    @Override
    protected VoxelShape getSinkShape(DoubleBlockHalf half, Direction facing) {
        if (half == DoubleBlockHalf.UPPER) {
            return TOP_SHAPES.get(facing);
        }
        return hasLegs ? BOTTOM_WITH_LEGS_SHAPES.get(facing) : BOTTOM_SHAPES.get(facing);
    }
}
