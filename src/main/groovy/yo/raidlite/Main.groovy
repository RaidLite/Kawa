/*
    For using kawa, you need download game to C drive (on steam) like this:
        C:/Program Files (x86)/Steam/steamapps/common/Mafia Online/out-windows/MafiaOnline.jar

    And you should download Python (tested on 3.10, 3.11) and download Google Play Scraper
        via 'pip install google_play_scraper'
        or if you have uv:
            uv pip install google_play_scraper --system

    Because its only variant to get always working version (Steam and iOS have magic version);

    Also you need delete in jar of game (via 7z) license file for Croupier;

    Run croupier (like Spigot core for Minecraft, but for MafiaOnline):
        Croupier.init(args)

    Also you can make plugins in directory /plugins/ but only supported Groovy;

    Inspect emits:
        Inspector.inspect()

    Connecting to server:
        import com.kartuzov.mafiaonline.kc
        import static yo.raidlite.socket.MafSocket.*

        static func() {
            kc socket = createSocket()
            connect socket
        }

    For catching all in socket (kc) you can use:
        import static yo.raidlite.socket.MafSocket.*

        static func(kc socket) {
            ...
            catchAll socket
            ...
        }


    Example of sending methods:
        import static yo.raidlite.emits.Simple.*

        static func(kc socket) {
            ...
            fastStart socket
            ...
        }

    Steps to decompile or just deobfuscate jar:
        1. Proguard.init() <- made /dump/mapping.txt (by the way, you can use it jadx (proguard inverted)
        2. ApplyMap.init() <- gets /dump/mapping.txt and apply mappings and makes /libs/game.jar
        3. Decompiler.init() <- gets /libs/game.jar and decompiles, out files save to /libs/out

*/

package yo.raidlite

import com.kartuzov.mafiaonline.kc

import static yo.raidlite.emits.Simple.getNumberOnline
import static yo.raidlite.socket.MafSocket.*

@SuppressWarnings('unused')
class Main {

    // Simple use of code

    static main(String[] args) {
        kc socket = createSocket()
        connect socket
        on socket, 'NumberOnline', { print it[0] } // print number of online
        getNumberOnline socket
    }
}