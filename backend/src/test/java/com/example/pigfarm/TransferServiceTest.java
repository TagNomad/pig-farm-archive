package com.example.pigfarm;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.pigfarm.domain.Pen;
import com.example.pigfarm.domain.Pig;
import com.example.pigfarm.domain.TransferEvent;
import com.example.pigfarm.mapper.PenMapper;
import com.example.pigfarm.mapper.PigMapper;
import com.example.pigfarm.mapper.TransferEventMapper;
import com.example.pigfarm.service.TransferService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class TransferServiceTest {
    private final PigMapper pigMapper = Mockito.mock(PigMapper.class);
    private final PenMapper penMapper = Mockito.mock(PenMapper.class);
    private final TransferEventMapper transferEventMapper = Mockito.mock(TransferEventMapper.class);
    private final TransferService transferService = new TransferService(pigMapper, penMapper, transferEventMapper);

    @Test
    void transferInsertsEventAndUpdatesPigAndPenCounts() {
        Pig pig = new Pig();
        pig.setId(1L);
        pig.setCurrentPenId(10L);
        pig.setStatus("在养");
        Pen source = pen(10L, 20, 6);
        Pen target = pen(20L, 20, 3);
        when(pigMapper.findById(1L)).thenReturn(pig);
        when(penMapper.findByIdForUpdate(10L)).thenReturn(source);
        when(penMapper.findByIdForUpdate(20L)).thenReturn(target);

        TransferEvent event = new TransferEvent();
        event.setPigId(1L);
        event.setTargetPenId(20L);
        event.setTransferDate(LocalDate.now());
        event.setReason("分栏");

        TransferEvent saved = transferService.transfer(event);

        assertThat(saved.getSourcePenId()).isEqualTo(10L);
        verify(transferEventMapper).insert(event);
        verify(penMapper).decreaseCount(10L, 1);
        verify(penMapper).increaseCount(20L, 1);
        verify(pigMapper).updatePen(1L, 20L);
    }

    private Pen pen(Long id, int capacity, int current) {
        Pen pen = new Pen();
        pen.setId(id);
        pen.setStatus("NORMAL");
        pen.setCapacity(capacity);
        pen.setCurrentCount(current);
        return pen;
    }
}
