cordova.define("com.ctbc.tw.plugin.vibration.VibrationPlugin", function(require, exports, module) {

  var exec = require('cordova/exec');
  
  exports.vibrate = function (arg0, success, error) {
      exec(success, error, 'Vibration', 'vibrate', [arg0]);
  };
  
  });