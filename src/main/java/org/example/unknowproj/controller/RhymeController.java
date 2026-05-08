package org.example.unknowproj.controller;

import org.example.unknowproj.common.result.ApiResult;
import org.example.unknowproj.dao.UserFavoriteDao;
import org.example.unknowproj.dao.UserHistoryDao;
import org.example.unknowproj.dto.RhymeQueryRequest;
import org.example.unknowproj.dto.RhymeQueryResponse;
import org.example.unknowproj.entity.UserFavorite;
import org.example.unknowproj.entity.UserHistory;
import org.example.unknowproj.service.RhymeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 韵脚检索 API 控制器
 */
@RestController
@RequestMapping("/api/rhyme")
public class RhymeController {

    @Autowired
    private RhymeService rhymeService;

    @Autowired
    private UserHistoryDao userHistoryDao;

    @Autowired
    private UserFavoriteDao userFavoriteDao;

    /**
     * 韵脚查找接口
     *
     * @param request 查询请求 { text, type }
     * @return 韵脚匹配结果
     */
    @PostMapping("/find")
    public ApiResult<RhymeQueryResponse> findRhymes(@Valid @RequestBody RhymeQueryRequest request) {
        // 保存搜索历史
        UserHistory history = new UserHistory();
        history.setSearchText(request.getText());
        history.setQueryType(request.getType());
        userHistoryDao.save(history);

        RhymeQueryResponse response = rhymeService.findRhymes(request.getText(), request.getType());
        return ApiResult.success(response);
    }

    /**
     * 获取搜索历史
     *
     * @return 最近20条搜索历史
     */
    @GetMapping("/history")
    public ApiResult<List<UserHistory>> getHistory() {
        List<UserHistory> list = userHistoryDao.findTop20ByOrderByCreateTimeDesc();
        return ApiResult.success(list);
    }

    /**
     * 收藏韵脚
     *
     * @param body { content, contentType, sourceText }
     * @return 收藏结果
     */
    @PostMapping("/favorite")
    public ApiResult<UserFavorite> addFavorite(@RequestBody Map<String, String> body) {
        UserFavorite favorite = new UserFavorite();
        favorite.setContent(body.get("content"));
        favorite.setContentType(body.get("contentType"));
        favorite.setSourceText(body.get("sourceText"));
        userFavoriteDao.save(favorite);
        return ApiResult.success(favorite);
    }

    /**
     * 获取收藏列表
     *
     * @return 最近50条收藏
     */
    @GetMapping("/favorite")
    public ApiResult<List<UserFavorite>> getFavorites() {
        List<UserFavorite> list = userFavoriteDao.findTop50ByOrderByCreateTimeDesc();
        return ApiResult.success(list);
    }

    /**
     * 取消收藏
     *
     * @param id 收藏ID
     * @return 操作结果
     */
    @DeleteMapping("/favorite/{id}")
    public ApiResult<Void> deleteFavorite(@PathVariable Long id) {
        userFavoriteDao.deleteById(id);
        return ApiResult.success();
    }
}
