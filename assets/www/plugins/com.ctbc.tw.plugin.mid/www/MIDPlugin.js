cordova.define("com.ctbc.tw.plugin.mid.MIDPlugin", function(require, exports, module) {
var exec = require('cordova/exec');

exports.doPaaSMID = function (reqSeq, midProfile, sessionKey, msisdn, clauserVer, birthday, rocId, success, error) {
    exec(success, error, 'MIDPlugin', 'doPaaSMID', [reqSeq, midProfile, sessionKey, {
        "birthday":birthday,
        "clauserVer":clauserVer,
        "msisdn":msisdn,
        "rocId":rocId
    }]);
};

exports.doPaaSMsisdnAuth = function (reqSeq, midProfile, sessionKey, msisdn, clauserVer, success, error) {
    exec(success, error, 'MIDPlugin', 'doPaaSMsisdnAuth', [reqSeq, midProfile, sessionKey, msisdn, clauserVer]);
};

exports.setSysParams = function (key, value, success, error) {
    exec(success, error, 'MIDPlugin', 'setSysParams', [key, value]);
};

});
