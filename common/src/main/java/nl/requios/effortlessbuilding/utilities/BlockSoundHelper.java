package nl.requios.effortlessbuilding.utilities;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Plays a block's place/break sound using the 26.4 data-driven {@link BlockSoundSet}
 * (which replaced SoundType). Plays nothing if the sound set has no such sound.
 */
public final class BlockSoundHelper {
    private BlockSoundHelper() {}

    public static void play(Level level, BlockPos pos, BlockState state, boolean breaking, float volumeScale) {
        BlockSoundSet sounds = state.getSounds(level);
        var sound = breaking ? sounds.breakSound() : sounds.placeSound();
        sound.ifPresent(holder -> level.playLocalSound(pos, holder, SoundSource.BLOCKS,
                sounds.volume() * volumeScale, sounds.pitch(), false));
    }
}
