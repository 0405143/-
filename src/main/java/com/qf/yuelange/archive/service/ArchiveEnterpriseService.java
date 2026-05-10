package com.qf.yuelange.archive.service;

import com.qf.yuelange.archive.support.ArchiveBookMapperSupport;
import com.qf.yuelange.mybatis.entity.ArcEnterpriseApplyEntity;
import com.qf.yuelange.mybatis.entity.ArcEnterpriseEntity;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseApplyMapper;
import com.qf.yuelange.mybatis.mapper.ArcEnterpriseMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArchiveEnterpriseService {

    @Resource
    private ArcEnterpriseMapper arcEnterpriseMapper;
    @Resource
    private ArcEnterpriseApplyMapper arcEnterpriseApplyMapper;

    public List<Map<String, Object>> list() {
        return arcEnterpriseMapper.selectAll().stream()
                .map(ArchiveBookMapperSupport::enterpriseToMap)
                .collect(Collectors.toList());
    }

    public void apply(Long userId, Long enterpriseId, String realname, String mobile, String position) {
        ArcEnterpriseApplyEntity ex = arcEnterpriseApplyMapper.selectByUserId(userId);
        if (ex == null) {
            arcEnterpriseApplyMapper.insert(userId, enterpriseId,
                    realname == null ? "" : realname,
                    mobile == null ? "" : mobile,
                    position == null ? "" : position);
        } else {
            arcEnterpriseApplyMapper.updateByUserId(userId, enterpriseId,
                    realname == null ? "" : realname,
                    mobile == null ? "" : mobile,
                    position == null ? "" : position);
        }
    }

    public Map<String, Object> my(Long userId) {
        ArcEnterpriseApplyEntity rec = arcEnterpriseApplyMapper.selectByUserId(userId);
        Map<String, Object> m = new LinkedHashMap<>();
        if (rec == null) {
            m.put("has_record", 0);
            m.put("enterprise_id", 0);
            m.put("apply_status", 0);
            return m;
        }
        m.put("has_record", 1);
        Long eid = rec.getEnterpriseId();
        m.put("enterprise_id", eid == null ? 0 : eid);
        m.put("apply_status", rec.getStatus() == null ? 0 : rec.getStatus());
        m.put("realname", rec.getRealname() == null ? "" : rec.getRealname());
        m.put("mobile", rec.getMobile() == null ? "" : rec.getMobile());
        m.put("position", rec.getPosition() == null ? "" : rec.getPosition());
        if (eid != null && eid > 0) {
            ArcEnterpriseEntity ent = arcEnterpriseMapper.selectById(eid);
            if (ent != null) {
                m.put("enterprise_name", ent.getName() == null ? "" : ent.getName());
            }
        }
        return m;
    }
}
