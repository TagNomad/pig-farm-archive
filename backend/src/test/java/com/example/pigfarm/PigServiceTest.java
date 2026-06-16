package com.example.pigfarm;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.Pen;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.mapper.PenMapper;
import com.example.pigfarm.mapper.PigMapper;
import com.example.pigfarm.service.PigService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PigServiceTest {
    private final PigMapper pigMapper = Mockito.mock(PigMapper.class);
    private final PenMapper penMapper = Mockito.mock(PenMapper.class);
    private final PigService pigService = new PigService(pigMapper, penMapper);

    @Test
    void createRejectsDuplicateEarTag() {
        Pig pig = new Pig();
        pig.setEarTag("ET001");
        pig.setCurrentPenId(1L);
        when(pigMapper.findByEarTag("ET001")).thenReturn(new Pig());

        assertThatThrownBy(() -> pigService.create(pig)).isInstanceOf(BusinessException.class);
        verify(pigMapper, never()).insert(pig);
    }

    @Test
    void createRejectsFullPen() {
        Pig pig = new Pig();
        pig.setEarTag("ET002");
        pig.setCurrentPenId(1L);
        Pen pen = new Pen();
        pen.setId(1L);
        pen.setStatus("NORMAL");
        pen.setCapacity(10);
        pen.setCurrentCount(10);
        when(pigMapper.findByEarTag("ET002")).thenReturn(null);
        when(penMapper.findByIdForUpdate(1L)).thenReturn(pen);

        assertThatThrownBy(() -> pigService.create(pig)).hasMessageContaining("容量不足");
        verify(pigMapper, never()).insert(pig);
    }
}
