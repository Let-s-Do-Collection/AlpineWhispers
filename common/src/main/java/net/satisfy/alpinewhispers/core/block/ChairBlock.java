package net.satisfy.alpinewhispers.core.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.satisfy.foundation.util.ShapeUtil;

import java.util.EnumMap;
import java.util.Map;

public class ChairBlock extends net.satisfy.foundation.block.ChairBlock {
    private static final VoxelShape LOWER = Shapes.or(
            Shapes.box(0.1875, 0.9375, 0.6875, 0.8125, 1, 0.8125),
            Shapes.box(0.1875, 0.5, 0.1875, 0.8125, 0.625, 0.8125),
            Shapes.box(0.1875, 0, 0.6875, 0.3125, 0.9375, 0.8125),
            Shapes.box(0.6875, 0, 0.6875, 0.8125, 0.9375, 0.8125),
            Shapes.box(0.25, 0.25, 0.25, 0.75, 0.375, 0.75),
            Shapes.box(0.1875, 0, 0.1875, 0.3125, 0.5, 0.3125),
            Shapes.box(0.6875, 0, 0.1875, 0.8125, 0.5, 0.3125));
    private static final VoxelShape UPPER = Shapes.box(0.1875, 0, 0.6875, 0.8125, 0.3125, 0.8125);
    private static final Map<Direction, VoxelShape> LOWER_SHAPES = new EnumMap<>(Direction.class);
    private static final Map<Direction, VoxelShape> UPPER_SHAPES = new EnumMap<>(Direction.class);

    static {
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            LOWER_SHAPES.put(direction, ShapeUtil.rotateShape(Direction.NORTH, direction, LOWER));
            UPPER_SHAPES.put(direction, ShapeUtil.rotateShape(Direction.NORTH, direction, UPPER));
        }
    }

    public ChairBlock(Properties settings) {
        super(settings, -0.2);
    }

    @Override
    protected VoxelShape getChairShape(DoubleBlockHalf half, Direction facing) {
        return half == DoubleBlockHalf.UPPER ? UPPER_SHAPES.get(facing) : LOWER_SHAPES.get(facing);
    }
}
