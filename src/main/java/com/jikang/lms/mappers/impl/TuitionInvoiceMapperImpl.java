package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.TuitionInvoiceDto;
import com.jikang.lms.domain.entities.TuitionInvoiceEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class TuitionInvoiceMapperImpl implements Mapper<TuitionInvoiceEntity, TuitionInvoiceDto> {
    final private ModelMapper modelMapper;

    public TuitionInvoiceMapperImpl(final ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public TuitionInvoiceDto mapTo(TuitionInvoiceEntity tuitionInvoiceEntity) {
        return modelMapper.map(tuitionInvoiceEntity, TuitionInvoiceDto.class);
    }

    @Override
    public TuitionInvoiceEntity mapFrom(TuitionInvoiceDto tuitionInvoiceDto) {
        return modelMapper.map(tuitionInvoiceDto, TuitionInvoiceEntity.class);
    }
}
