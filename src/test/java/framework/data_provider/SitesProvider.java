package framework.data_provider;

import org.testng.annotations.DataProvider;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.net.UnknownHostException;

import static framework.Logger.*;
import static framework.PropertyReader.getSBSDomainURL;
import static pageobject.common.CommonThings.HOME_PAGE_PROPERTY;

public class SitesProvider {

    @DataProvider
    public static Object[][] provideSbsDomains() {
        return new Object[][]{
                {"sbs"},
                {"uudet"},
                {"sikre"},
                {"wettanbieterbonus"},
                {"wette"},
                {"wettanbieteroesterreich"},
                {"wettanbieterschweiz"},
                {"bsb_canada"},
                {"canadian"},
                {"fogadas"},
                {"legal"},
                {"onlinecasino"},
                {"paris"},
                {"sbs_malasia"},
                {"casinoohne1eurolimit"},
                {"casinoohneanmeldung"},
                {"casinoohnelizenz"},
                {"casinoohneoasis"},
                {"casinoohneverifizierung"},
                {"bestsportsbettingflorida"},
                {"bestsportsbettingcalifornia"},
                {"bestsportsbettingtexas"},
                {"neueonlinecasinos"},
                {"casinoohnesperrdatei"},
                {"nieuwcasinonederland"},
                {"seriosecasinoohnelizenz"},
                {"newkoreancasinos"},
                {"newjapanesecasinos"},
                {"belmontstakesbettingsites"},
                {"bestanonymouscasinos"},
                {"bestecasinozondercruks"},
                {"bestenorskecasino"},
                {"casinoohnelugas"},
                {"casinosite"},
                {"echtgeldpoker"},
                {"fairbettingsites"},
                {"instantcasinos"},
                {"kasyno-online-polskie"},
                {"kentuckyderbybettingsites"},
                {"neuewettanbieter"},
                {"nonadmcasino"},
                {"norskecasinoeronline"},
                {"offshorepokersites"},
                {"onlinecasinozondercruks"},
                {"onlinepokerdeutschland"},
                {"preaknessstakesbetting"},
                {"safestbettingsites"},
                {"sportwettenohneverifizierung"},
                {"topcasinoviet"},
                {"wettanbieterohnelimit"},
                {"wettanbieterohneoasis"},
                {"wettenohneanmeldung"},
                {"safestcasinosites"},
                {"cryptocasinosuk"},
                {"casinoapps"},
                {"bitcoincasinos"},
                {"casinoohnelimit.eu"},
                {"casinoohnelimit.net"},
                {"casinoohneverifizierung.net"},
                {"onlinecasinoschweiz.bet"},
                {"nyecasinonorge.net"},
                {"bestuitbetalendecasinos.com"},
                {"bestegoksites.bet"},
                {"bestuitbetalendecasinos.com"},
                {"casinozondervergunning.net"},
                {"najlepsze-kasyna-online.org"},
                {"casinotructuyenonline.com"},
                {"nhacaitructuyen.bet"},
                {"kriptokazino"},
                {"nejlepsionlinecasino"},
                {"casinoenlinea"},
                {"eniyibahissiteleri"},
                {"apostas"},
                {"cassinoonline"},
                {"cadobongda.bet"},
                {"argentinacasino"},
                {"argentinacasinoonline"},
                {"casinoonlineargentina"},
                {"ethereum-casino"},
                {"bettingsitesreviewed"},
                {"onlinesportsbooks"},
                {"besteonlinecasinosnederland"},
                {"casinoenligne"},
                {"casinozonderlimiet.co"},
                {"bestecasinozonderlimiet"},
                {"casinozonderlimiet.bet"},
                {"casinoonlinemexico.bet"},
                {"casinoonlinemexico.ltd"},
                {"casinofever"},
                {"cheltenhambettingsites.co.uk"},
                {"cheltenhambettingoffers.net"},
                {"pokerbonusvergleich.com"},
                {"bainry.ch"},
                {"casinozonderlicentie.io"},
                {"eniyibahissiteleri10.co"},
                {"nejlepsipenazenka.cz"},
                {"plinkohra.sk"},
                {"kladionica.com"},
                {"bedstecasinoudenrofus.com"},
                {"topslots.bet"},
                {"bestonlinecasinos.ltd"},
                {"poker-online.com"},
                {"casinosenligne.com"},
                {"gigadatcasino.com"},
                {"canadacryptocasinos.ltd"},
                {"casinoonlinecolombia.ltd"},
                {"casinoonlinecolombia.bet"},
                {"japanesebetting.com"},
        };
    }

    @DataProvider(parallel = true)
    public Object[][] provideAvailableDomains() {
        Object[][] initialDomains = provideSbsDomains();
        List<Object[]> availableDomains = new ArrayList<>();

        for (Object[] domainData : initialDomains) {
            String domain = (String) domainData[0];
            if (isSiteAvailable(domain)) {
                availableDomains.add(new Object[]{domain});
            }
        }

        return availableDomains.toArray(new Object[0][]);
    }

    public static List<URL> getUnavailableSites() {
        Object[][] initialDomains = provideSbsDomains();
        List<URL> unavailableSites = new ArrayList<>();

        for (Object[] domainData : initialDomains) {
            String domain = (String) domainData[0];
            if (!isSiteAvailable(domain)) {
                unavailableSites.add(getSBSDomainURL(HOME_PAGE_PROPERTY, domain));
            }
        }

        return unavailableSites;
    }

    private static boolean isSiteAvailable(String domain) {
        URL siteUrl = getSBSDomainURL(HOME_PAGE_PROPERTY, domain);
        info("Checking site availability on " + siteUrl);

        try {
            HttpURLConnection connection = (HttpURLConnection) Objects.requireNonNull(siteUrl).openConnection();

            connection.setInstanceFollowRedirects(false);
            connection.setRequestMethod("HEAD");
            int responseCode = connection.getResponseCode();

            return responseCode != 500 && responseCode != 404 && responseCode != 401 && responseCode != 301;
        } catch (UnknownHostException e) {
            info("UnknownHostException: " + e.getMessage());
            return false;
        } catch (Exception e) {
            info("Exception while checking site availability: " + e.getMessage());
            return false;
        }
    }
}
