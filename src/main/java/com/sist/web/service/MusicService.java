package com.sist.web.service;

import java.util.*;

import com.sist.web.vo.*;

public interface MusicService {
	public List<MusicVO> musicListData(Map map);
	public int musicTotalPage();
}
