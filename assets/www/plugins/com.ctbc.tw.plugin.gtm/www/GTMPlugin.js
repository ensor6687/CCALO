cordova.define("com.ctbc.tw.plugin.gtm.GTMPlugin", function(require, exports, module) {
var exec = require('cordova/exec');

/**
 * 初始化 GTM
 * @param {*} eventName: event 名稱
 * @param {*} params: object, event 的參數
 * @param {*} success: success callback
 * @param {*} error: error callback
 */
exports.initFirebase = function (success, error) {
    exec(success, error, 'GTMPlugin', 'initFirebase', []);
};

/**
 * 呼叫 GTM 的 logEvent
 * @param {*} eventName: event 名稱
 * @param {*} params: object, event 的參數
 * @param {*} success: success callback
 * @param {*} error: error callback
 */
exports.sendEvent = function (eventName, params, success, error) {
    exec(success, error, 'GTMPlugin', 'sendEvent', [eventName, params]);
};

/**
 * 呼叫 GTM 的 setUserProperty
 * 注意，WL.Client.reloadApp() 之後這些值還會保留，請傳入 null value 來移除
 * 
 * @param {*} params: object, 要設定的 key/value pairs, 可多筆
 * @param {*} success: success callback
 * @param {*} error: error callback
 */
exports.setUserProperty = function (params, success, error) {
    exec(success, error, 'GTMPlugin', 'setUserProperty', [params]);
};

/**
 * 呼叫 GTM 的 setDefaultEventParameters，將參數設為預設
 * 注意，WL.Client.reloadApp() 之後這些預設值還會保留，請傳入 null value 來移除
 * @param {*} params object, event 的參數
 * @param {*} success: success callback
 * @param {*} error: error callback
 */
exports.setDefaultEventParameters = function (params, success, error) {
    exec(success, error, 'GTMPlugin', 'setDefaultEventParameters', [params]);
};

});
