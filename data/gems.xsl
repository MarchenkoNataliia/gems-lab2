<!--  Розбиває список Gem на підсписки за характеристикою Preciousness (групування Мюнха)  -->
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:output method="xml" encoding="UTF-8" indent="yes"/>
    <xsl:strip-space elements="*"/>
    <xsl:key name="by-preciousness" match="Gem" use="Preciousness"/>
<xsl:template match="/Gems">
    <Gems>
        <xsl:for-each select="Gem[generate-id() = generate-id(key('by-preciousness', Preciousness)[1])]">
            <xsl:variable name="groupName">
                <xsl:choose>
                    <xsl:when test="Preciousness = 'дорогоцінний'">Precious</xsl:when>
                    <xsl:otherwise>SemiPrecious</xsl:otherwise>
                </xsl:choose>
            </xsl:variable>
         <xsl:element name="{$groupName}">
            <xsl:apply-templates select="key('by-preciousness', Preciousness)"/>
         </xsl:element>
        </xsl:for-each>
    </Gems>
</xsl:template>
<!--  Копіює елементи без зайвих оголошень просторів імен (xmlns:xsi)  -->
<xsl:template match="*">
    <xsl:element name="{local-name()}">
        <xsl:copy-of select="@*"/>
        <xsl:apply-templates/>
    </xsl:element>
    </xsl:template>
</xsl:stylesheet>   