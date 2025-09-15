package com.situ.serviceImpl;

import com.situ.mapper.Card_Mapper;
import com.situ.pojo.Card;
import com.situ.service.Card_service;
import com.situ.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Card_serviceImpl extends BaseServiceImpl<Card> implements Card_service {

    @Autowired
    public Card_serviceImpl(Card_Mapper mapper) {
        super.setMapper(mapper);
    }

    @Override
    public void insert(Card card) {
        if (card.getCreatedate() == null || card.getCreatedate().isEmpty()) {
            card.setCreatedate(DateUtils.getNowtime());
        }

        if (card.getCount() == null && card.getTocount() != null) {
            card.setCount(card.getTocount());
        } else if (card.getCount() == null) {
            card.setCount(0);
        }

        if (card.getStatus() == null) {
            card.setStatus(0);
        }

        if (card.getComplte() == null) {
            card.setComplte(0);
        }

        if (card.getIsdel() == null) {
            card.setIsdel(0);
        }

        if (card.getPayinfo_id() == null) {
            card.setPayinfo_id(0);
        }

        super.insert(card);
    }

    @Override
    public void update(Card card) {
        if (card.getIsdel() == null) {
            card.setIsdel(0);
        }

        if (card.getComplte() == null) {
            card.setComplte(0);
        }

        super.update(card);
    }
}
