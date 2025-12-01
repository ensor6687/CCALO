var World = {
    ndata:"",
    isIOS:false,
    currencyArr:{},
    ncurrency:"",
    passmsg:"",
    timeout:null,
    debugmode:false, //新增debug mode
    isRecognize:false,
    init: function initFn() {
        //以下為andriod設定, iOS 會走setIOS
        document.getElementById("toPay").value = "綁定 Google Pay";
        document.getElementById("toPay").onclick = function(){location.href="ctbcmobilebank://?task_id=twrbm_wallet_ot003";AR.platform.sendJSONObject( { action: 'close_ar' });};
        document.getElementById("todiscount").onclick = function(){location.href="ctbcmobilebank://?task_id=twrbm_card_qu021&defautIndex=1";AR.platform.sendJSONObject( { action: 'close_ar' });};

        document.getElementById("rateInput").onkeyup = function(){
            World.chRate();
        };
        document.getElementById("rateInput").onpaste = function(){setTimeout(function() {
            World.chRate();
        }, 250);};
        
        let fullWindowHeight = window.innerHeight;
        window.addEventListener("resize", function() {
            if(window.innerHeight == fullWindowHeight) {
                document.getElementById("hkb").style.display = "block";
            } else if(window.innerHeight < fullWindowHeight*0.9) {
                document.getElementById("hkb").style.display = "none";
            }
        });

        document.getElementById("showModal").onclick = function(){
            document.getElementById("selectBox").style.display = "block";
            var elements = document.getElementsByClassName("btactive");
            for (var i = 0; i < elements.length; i++) {
                elements[i].classList.remove("btactive");
            }
            document.getElementById(World.ncurrency).classList.add("btactive");
        };

        //StepFind 匯率選單按鈕事件綁定
        var elements = document.getElementsByClassName("inbox-item");
        var clickFUNC = function(e) {
           World.ncurrency = this.id;
           document.getElementById("selectBox").style.display = "none";
           World.chRate();
        };

        for (var i = 0; i < elements.length; i++) {
            elements[i].addEventListener('click', clickFUNC, false);
        }

        document.getElementById("rateInput").onblur = function() {
           AR.platform.sendJSONObject( { action: 'resetfoucs' });  
        };


    }
    //顯示開始畫面
    ,showStepStart:function showStepStart(){
        //載入DEBUG Message
       this.isRecognize = false;
   if(World.timeout!=null){
       clearTimeout(World.timeout);
       World.timeout = null;
   }
   if(World.debugmode){
       document.getElementById("debug").style.display = "block";
       document.getElementById("debug").innerHTML = "目前位置："+this.ndata.current.country+"｜目前幣別:"+this.ndata.current.currency;
       }
   document.getElementById("step1").style.display = "block";
   document.getElementById("step2").style.display = "none";
   document.getElementById("step3").style.display = "none";
   document.getElementById("loading").style.display = "none";
    }
    //顯示匯率轉換畫面
    ,showStepFind:function showStepFind(){
        //載入DEBUG Message
        if(World.timeout!=null){
            clearTimeout(World.timeout);
            World.timeout = null;
        }
        document.getElementById("step1").style.display = "none";
        document.getElementById("step2").style.display = "block";
        document.getElementById("step3").style.display = "none";
        document.getElementById("loading").style.display = "none";
        if(World.debugmode){
            document.getElementById("debug").innerHTML = "位置幣別："+this.ndata.current.currency+"｜掃描幣別:"+this.ncurrency+"｜掃描結果:"+this.passmsg;
        }
    }
    //顯示小B錯誤提示訊息
    ,showStepNoFind:function showStepNoFind(){
        if(World.timeout!=null){
            clearTimeout(World.timeout);
            World.timeout = null;
        }
        document.getElementById("step1").style.display = "none";
        document.getElementById("step2").style.display = "none";
        document.getElementById("step3").style.display = "block";
        document.getElementById("loading").style.display = "none";
    }
    //設定SDK參數
    ,setData:function setData(jsonString){
        this.ndata = jsonString;
        this.ndata.scanInfo.forEach(element => {
            element.rateInfo.forEach(oitem=> {
                World.currencyArr[oitem.currency] =  oitem.rate;
            })
        });
        document.getElementById("tiptxt").innerHTML=this.ndata.aem.support;
        document.getElementById("infotxt").innerHTML=this.ndata.aem.remark;
        document.getElementById("noResult").innerHTML=this.ndata.aem.noResult;
        World.showStepStart();
    }
    //匯率轉換主程式 接收數字
    ,setRate:function setRate(rate,currency){

        if(rate == null || rate == undefined || rate == "" || rate == "undefined" || rate == "null"){
            World.showStepNoFind();
            return;
        }

        
        rate = rate.split('o').join('0');//字母o取代成0字串
        if(rate.match(/\d+\,\d{2}(\D|$)/) != null){
            rate = rate.substring(0, rate.lastIndexOf(',')) + "." + rate.substring(rate.lastIndexOf(',')+1); //美元將,取代成小數點
        }
        rate = rate.split(',').join(''); //將,取代成空字串

        this.ncurrency = currency;
        //判斷未掃描到gps使用幣別
        if(this.ncurrency==""||this.ncurrency== undefined){
            this.ncurrency= World.ndata.current.currency;
        }
         //處理空白 日韓元小數點
         var count = (rate.match(/\./g) || []).length;
         if(count>1){
            rate = rate.replace(/\./g, (i => m => !i++ ? m : '')(0));
        }
        //處理只有小數點或第一個字為小數點，去掉開頭小數點
        if(rate.indexOf(".") == 0){
            rate = rate.slice(1, rate.length);  	   
        }
        //處理只有小數點或最後一個字為小數點，去掉結尾小數點
        if(rate.indexOf(".") == rate.length-1){
            rate = rate.slice(0, rate.length-1);  		
        }
        if( this.ncurrency=="JPY"|| this.ncurrency=="KRW"){
            rate = rate.replace(".","");
        }
        document.getElementById("rateInput").value = rate;
        rate = rate.trim();
        //預設人在台灣且掃描不到符號
        if(this.ncurrency=="TWD"||this.ncurrency==undefined||this.ncurrency == null||this.ncurrency == ""){
            this.ncurrency = "USD";
        }
        if(rate == null || rate == undefined || rate == "" || rate == "undefined" || rate == "null"){
            World.showStepNoFind();
        }else{
            World.showStepFind();
            World.chRate();
        }
    }
    //匯率轉換 計算結果
    ,chRate:function chRage(){
        mvalue = document.getElementById("rateInput").value;
        if(this.ncurrency=="USD"){
            document.getElementById("flag").src = "assets/us.png";
            document.getElementById("cname").innerHTML = "美元";
        }
        if(this.ncurrency=="JPY"){
            document.getElementById("flag").src = "assets/jp.png";
            document.getElementById("cname").innerHTML = "日圓";
        }
        if(this.ncurrency=="KRW"){
            document.getElementById("flag").src = "assets/kr.png";
            document.getElementById("cname").innerHTML = "韓圜";
        }
        if(this.ncurrency=="CNY"){
            document.getElementById("flag").src = "assets/ch.png";
            document.getElementById("cname").innerHTML = "人民幣";
        }
        document.getElementById("ncc").innerHTML = "參考即期買匯<br>1"+this.ncurrency+" = "+World.currencyArr[this.ncurrency]+" TWD";
        document.getElementById("udate").innerHTML = "更新時間:"+World.ndata.current.updateDt;
        if(!/^-?[\d.]+(?:e-?\d+)?$/.test(mvalue)) {
            document.getElementById("er1").innerHTML = "請輸入數字"
            document.getElementById("rateCon").style.border = "1.5px solid #FF625E";
            document.getElementById("resultInput").innerText = "—";
            return;
           }
        if(this.ncurrency=="USD"||this.ncurrency=="CNY"){
            document.getElementById("rateInput").value=mvalue.match(/^\d+(?:\.\d{0,2})?/);
            document.getElementById("er1").innerHTML = ""
            document.getElementById("rateCon").style.border = "1px solid #d8dfe3";
        }else{
              //驗證 顯示數字錯誤
            if(mvalue.includes(".")){
                document.getElementById("er1").innerHTML = "請輸入正整數"
                //修正輸入錯誤框 1.5px
                document.getElementById("rateCon").style.border = "1.5px solid #FF625E";
                document.getElementById("resultInput").innerText = "—";
                return;
            }else{
                document.getElementById("er1").innerHTML = ""
                document.getElementById("rateCon").style.border = "1px solid #d8dfe3";
            }

        }
        if(mvalue=="0"||mvalue==""||mvalue==0){
            document.getElementById("resultInput").innerText = "—";
        }else{
            document.getElementById("resultInput").innerText = (World.currencyArr[this.ncurrency]*mvalue).toFixed(2);
        }
    }
    //輔助函式 IOS按鈕設定
    ,setIOS: function setIOS() {
        this.isIOS = true;
        document.getElementById("toPay").onclick = function(){
            AR.platform.sendJSONObject( { action: 'ctbcmobilebank://?task_id=twrbm_wallet_ot002' });
        };
        document.getElementById("todiscount").onclick = function(){
            AR.platform.sendJSONObject( { action: 'ctbcmobilebank://?task_id=twrbm_card_qu021&defautIndex=1' });
        };
        document.getElementById("toPay").value = "綁定 Apple Pay";

        document.getElementById("rateInput").type = "number"; //andriod 使用 tel, ios使用 number

    }
    //啟動畫面辨識
    ,recognize:function recognize(){
        if(this.isRecognize){
            return;
        }
        this.isRecognize = true;
        AR.platform.sendJSONObject({ action: "recognizeImage" });
        if(World.timeout!=null){
            clearTimeout(World.timeout);
            World.timeout = null;
        }
        World.timeout = setTimeout(function(){
            if(document.getElementById("loading").style.display=="table"){
                World.showStepNoFind();
            }

         },3000);
    }
    ,showLoading:function showLoading(){
        document.getElementById("loading").style.display = "table";
        document.getElementById("step1").style.display = "none";
    }
    //顯示DEBUG訊息
    ,showmsg:function showmsg(msg){
        this.passmsg = msg;
    },
    finish: function finishFn() {
        AR.platform.sendJSONObject( { action: 'close_ar' });
    },
    callConfirm: function callConfirm(uri) {
        document.getElementById("dialogO").style.display = "block";
    }
    ,closeModal:function closeModal(){
        document.getElementById("dialogO").style.display = "none";
    },gotoCAL:function gotoCAL(){
        if (this.isIOS) {
            AR.platform.sendJSONObject( { action: 'ctbcmobilebank://?task_id=twrbm_fxrate_qu001&tabIdx=2' });

        }else{
            location.href="ctbcmobilebank://?task_id=twrbm_fxrate_qu001&tabIdx=2";
            AR.platform.sendJSONObject( { action: 'close_ar' });
        }
    }
};
World.init();
