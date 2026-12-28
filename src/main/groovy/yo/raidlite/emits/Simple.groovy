package yo.raidlite.emits

import com.kartuzov.mafiaonline.kc
import io.socket.emitter.Emitter
import org.json.JSONArray
import org.json.JSONObject

import java.security.SecureRandom

import static yo.raidlite.socket.MafSocket.smartEmit
import static yo.raidlite.utils.Tools.*

@SuppressWarnings('unused')
class Simple {

    static SecureRandom RANDOM = new SecureRandom()

    static Emitter getNumberOnline(kc socket) { smartEmit socket, 'NumberOnline', new JSONObject() }
    static Emitter getFindGroupRows(kc socket) { smartEmit socket, 'getFindGroupRows', new JSONObject() }
    static Emitter getGangsFightResult(kc socket) { smartEmit socket, 'getGangsFightResult', new JSONObject() }
    static Emitter getTop(kc socket) { smartEmit socket, 'Top', new JSONObject() }
    static Emitter getListOfServers(kc socket) { smartEmit socket, 'ListOfServers', new JSONObject() }
    static Emitter getRegions(kc socket) { smartEmit socket, 'getRegions', new JSONObject() }
    static Emitter getClansTop(kc socket) { smartEmit socket, 'getClansTop', new JSONObject() }
    static Emitter getOnlinePeople(kc socket, String name) { smartEmit socket, 'OnlineFriend', new JSONArray().put(name) }
    static Emitter getRegionChatPlayerPhoto(kc socket, String name) { smartEmit socket, 'GetRegionChatPlayerPhoto', new JSONArray().put(name)}
    static Emitter getRegionChatClanLogo(kc socket, String name) { smartEmit socket, 'GetRegionChatClanLogo', new JSONArray().put(name) }
    static Emitter leaveTown(kc socket) { smartEmit socket, 'LeaveTown', new JSONObject() }
    static Emitter enterRegionChat(kc socket) { smartEmit socket, 'EnterRegionChat', new JSONObject() }
    static Emitter exitRegionChat(kc socket) { smartEmit socket, 'ExitRegionChat', new JSONObject() }

    static Emitter sendPasswordToMail(kc socket, String name) {
        def payload = json(name: name)
        smartEmit socket, 'SendPasswordToMail', payload
    }

    static Emitter fastStart(kc socket) {
        def payload = json(
            role: 2,
            version: getGameVersion(),
            skinRole: 'mirn.jpg',
            skinShirt: 'Cart.jpg'
        )
        smartEmit socket, 'FastStart', payload
    }

    static Emitter login(kc socket, String login, String password) {
        def payload = json(
            login: login,
            password: password,
            version: getGameVersion(),
            isUsePassword: true,
            i: _deviceI,
            o: 2068136186
        )
        smartEmit socket, 'Login', payload
    }

    static Emitter register(kc socket, String login, String password) {
        def payload = json(login: login, password: password, i: _deviceI)
        smartEmit socket, 'Createlogin', payload
    }
}