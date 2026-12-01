/**
 * Copyright (c) 2002-2015, JWebUnit team.
 *
 * This file is part of JWebUnit.
 *
 * JWebUnit is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * JWebUnit is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with JWebUnit.  If not, see <http://www.gnu.org/licenses/>.
 */
package net.sourceforge.jwebunit.webdriver;

import com.gargoylesoftware.htmlunit.BrowserVersion;
import com.gargoylesoftware.htmlunit.Page;
import com.gargoylesoftware.htmlunit.WebClient;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;

/**
 * {@link HtmlUnitDriver} exposing the underlying HtmlUnit objects needed for features WebDriver does not cover
 * (expected JavaScript dialogs, timeouts, comments, raw downloaded content, cookies before the first page).
 */
class JWebUnitHtmlUnitDriver extends HtmlUnitDriver {

    JWebUnitHtmlUnitDriver(BrowserVersion version) {
        super(version);
    }

    WebClient webClient() {
        return getWebClient();
    }

    Page currentPage() {
        return lastPage();
    }
}
