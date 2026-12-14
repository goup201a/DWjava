package com.office.ex.memberMemo;

import java.util.ArrayList;

public class MemoService {
    MemoDao memoDao = new MemoDao();
    int memoNum = 1;

    
    public int writeMemo(String memId, MemoDto memoDto) {

        if (memId == null) {
            return 0;
        }

        memoDto.setMemoNum(memoNum);

        int result = memoDao.insertNewMemo(memId, memoDto);

        if (result == 1) {
            memoNum++;
        }

        return result;
    }

    public int updateMemo(String memId, MemoDto memoDto) {

        if (memId == null) {
            return 0;
        }

        return memoDao.updateMemo(memId, memoDto);
        
    }

    public int deleteMemo(String memId, MemoDto memoDto) {

        if (memId == null) {
            return 0;
        }

        return memoDao.deleteMemo(memId, memoDto);
        
    }

    public ArrayList<MemoDto> searchMemos(String memId) {

        if (memId == null) {
            return null;
        }

        return memoDao.searchMemos(memId);
        
    }

}
