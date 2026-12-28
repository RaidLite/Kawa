package yo.raidlite.utils

import org.json.JSONObject

class Tools {

    public static final _deviceI = '719a8f523b3dc106 ! com.simejikeyboard/com.baidu.simeji.SimejiIME ! null ! http://www.google.com http://www.google.co.uk ! SP1A.210812.016 ! 21081111RG ! unknown'
    public static final _serverUrl = 'http://mafiaonline.jcloud.kz'
    public static final _output = 'libs/game.jar'
    public static final _game = /C:\Program Files (x86)\Steam\steamapps\common\Mafia Online\out-windows\MafiaOnline.jar/
    public static final _mapping_file = /dump\mapping.txt/
    public static final _package = 'com/kartuzov/mafiaonline/'
    public static final _je = 'com/kartuzov/mafiaonline/je'

    static <T> JSONObject json(LinkedHashMap<String, T> values) {
        new JSONObject().tap { values.each { key, value -> it.put key, value } }
    }

    static int getGameVersion() {
        new ProcessBuilder('python', '-c', 'from google_play_scraper import app; print(app(\'com.kartuzov.mafiaonline\')[\'version\'])').start().inputStream.text.trim().toInteger()
    }
}
