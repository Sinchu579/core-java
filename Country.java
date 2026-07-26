class Country{
	
	public static String[] getStates(String country){
		
		if(country == "India"){
			String[] noOfStates = {"Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar", "Chhattisgarh", "Goa", 
								   "Gujarat", "Haryana", "Himachal Pradesh", "Jharkhand", "Karnataka", "Kerala",
								   "Madhya Pradesh", "Maharashtra", "Manipur", "Meghalaya", "Mizoram", "Nagaland", 
								   "Odisha", "Punjab", "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura",
								   "Uttar Pradesh", "Uttarakhand", "West Bengal"};
			return  noOfStates;
		}
		
		else if(country == "Australia"){
			String[] states = {"New South Wales", " Queensland", "South Australia", "South Australia", "Victoria", "Western Australia"};
			return states;
		}
		
		else if(country == "Austria"){
			String[] states = {"Burgenland", "Carinthia", "Lower Austria", "Upper Austria", "Salzburg", "Styria", "Tyrol", "Vorarlberg", "Vienna"};
			return states;
		}
		
		else if(country == "Afghanistan"){
			String[] states = {"Kabul", "Kandahar", "Herat", "Balkh", "Nangarhar"};
			return states;
		}
		
		else if(country == "Albania"){
			String[] states = {"Berat", "Diber", "Durres", "Elbasan", "Fier", "Gjirokaster", "Korce", "Kukes", "Lezhe", "Shkoder", "Tirane", "Vlore"};
			return states;
		}
		
		else if(country == "Algeria"){
			String[] states = {"Adrar", "Chlef", "Laghouat", "Oum El Bouaghi", "Batna", "Bejaia", "Biskra", "Blida", "Bouira", "Tamanrasset"};
			return states;
		}
		
		else if(country == "Andorra"){
			String[] states = {"Canillo", "Encamp", "Ordino", "La Massana", "Andorra la Vella", "Sant Julia de Loria", "Escaldes-Engordany"};
			return states;
		}
		
		else if(country == "Angola"){
			String[] states = {"Luanda", "Benguela", "Huambo", "Huila", "Cabinda", "Uige", "Zaire", "Cuando Cubango"};
			return states;
		}
		
		else if(country == "Antigua and Barbuda"){
			String[] states = {"Saint George", "Saint John", "Saint Mary", "Saint Paul", "Saint Peter", "Barbuda"};
			return states;
		}
		
		else if(country == "Argentina"){
			String[] states = {"Buenos Aires", "Cordoba", "Santa Fe", "Mendoza", "Tucuman", "Salta", "Chaco"};
			return states;
		}
		
		else if(country == "Armenia"){
			String[] states = {"Aragatsotn", "Ararat", "Armavir", "Gegharkunik", "Kotayk", "Lori", "Shirak", "Syunik", "Tavush", "Vayots Dzor"};
			return states;
		}
		
		else if(country == "Azerbaijan"){
			String[] states = {"Baku", "Ganja", "Sumqayit", "Lankaran", "Mingachevir", "Nakhchivan"};						   
			return states;
		}
		
		else if(country == "Bahamas"){
			String[] states = {"New Providence", "Grand Bahama", "Abaco", "Andros", "Eleuthera"};
			return states;
		}
		
		else if(country == "Bahrain"){
			String[] states = {"Capital", "Muharraq", "Northern", "Southern"};
			return states;
		}
		
		else if(country == "Bangladesh"){
			String[] states = {"Dhaka", "Chittagong", "Khulna", "Rajshahi", "Barisal", "Sylhet", "Rangpur", "Mymensingh"};
			return states;
		}
		
		else if(country == "Barbados"){
			String[] states = {"Christ Church", "Saint Andrew", "Saint George", "Saint James", "Saint John", "Saint Joseph"};
			return states;
		}
		
		else if(country == "Belarus"){
			String[] states = {"Brest", "Gomel", "Grodno", "Minsk", "Mogilev", "Vitebsk"};
			return states;
		}
		
		else if(country == "Belgium"){
			String[] states = {"Antwerp", "Brussels", "East Flanders", "Flemish Brabant", "Hainaut", "Liege", "Limburg", 
							   "Luxembourg", "Namur", "Walloon Brabant", "West Flanders"};
			return states;
		}

		else if(country == "Belize"){
			String[] states = {"Belize", "Cayo", "Corozal", "Orange Walk", "Stann Creek", "Toledo"};
			return states;
		}

		else if(country == "Benin"){
			String[] states = {"Alibori", "Atakora", "Atlantique", "Borgou", "Collines", "Donga", "Kouffo", "Littoral", 
							   "Mono", "Oueme", "Plateau", "Zou"};
			return states;
		}

		else if(country == "Bhutan"){
			String[] states = {"Bumthang", "Chukha", "Dagana", "Gasa", "Haa", 
							   "Lhuntse", "Mongar", "Paro", "Punakha", "Samdrup Jongkhar"};
			return states;
		}

		else if(country == "Bolivia"){
			String[] states = {"Beni", "Chuquisaca", "Cochabamba", "La Paz", "Oruro", "Pando", "Potosi", "Santa Cruz", "Tarija"};							   
			return states;
		}

		else if(country == "Bosnia and Herzegovina"){
			String[] states = {"Federation of Bosnia and Herzegovina", "Republika Srpska", "Brcko District"};
			return states;
		}

		else if(country == "Botswana"){
			String[] states = {"Central", "Ghanzi", "Kgalagadi", "Kgatleng", "Kweneng", "North-East", "North-West", "South-East", "Southern"};						   
			return states;
		}

		else if(country == "Brazil"){
			String[] states = {"Sao Paulo", "Rio de Janeiro", "Minas Gerais", "Bahia", "Parana", "Rio Grande do Sul", "Pernambuco"}; 							   
			return states;
		}

		else if(country == "Brunei"){
			String[] states = {"Belait", "Brunei-Muara", "Temburong", "Tutong"};
			return states;
		}

		else if(country == "Bulgaria"){
			String[] states = {"Sofia", "Plovdiv", "Varna", "Burgas", "Ruse", "Stara Zagora", "Pleven"};				   
			return states;
		}

		else if(country == "Burkina Faso"){
			String[] states = {"Boucle du Mouhoun", "Cascades", "Centre", "Centre-Est", "Centre-Nord", "Centre-Ouest", "Centre-Sud"};							   
			return states;
		}

		else if(country == "Burundi"){
			String[] states = {"Bubanza", "Bujumbura Mairie", "Bujumbura Rural", "Bururi", "Cankuzo", "Cibitoke", "Gitega"};							   
			return states;
		}

		else if(country == "Cabo Verde"){
			String[] states = {"Boa Vista", "Brava", "Maio", "Mosteiros", "Praia", "Ribeira Grande", "Sal", "Sao Vicente"};				   
			return states;
		}

		else if(country == "Cambodia"){
			String[] states = {"Phnom Penh", "Battambang", "Siem Reap", "Kampong Cham", "Kampot", "Takeo"};							   
			return states;
		}

		else if(country == "Cameroon"){
			String[] states = {"Adamawa", "Centre", "East", "Far North", "Littoral",  "North", "Northwest", "South", "Southwest", "West"};
			return states;
		}

		else if(country == "Canada"){
			String[] states = {"Alberta", "British Columbia", "Manitoba", "New Brunswick", "Newfoundland and Labrador", 
							   "Nova Scotia", "Ontario", "Prince Edward Island", "Quebec", "Saskatchewan"};
			return states;
		}

		else if(country == "Central African Republic"){
			String[] states = {"Bangui", "Bamingui-Bangoran", "Haute-Kotto", "Haut-Mbomou", "Kemo", "Lobaye", "Mambere-Kadei"};							   
			return states;
		}

		else if(country == "Chad"){
			String[] states = {"Batha", "Chari-Baguirmi", "Guera", "Kanem", "Lac", "Logone Occidental", "Mayo-Kebbi Est"};							   
			return states;
		}

		else if(country == "Chile"){
			String[] states = {"Santiago Metropolitan", "Valparaiso", "Biobio", "Araucania", "Los Lagos", "Antofagasta"};							   
			return states;
		}

		else if(country == "China"){
			String[] states = {"Beijing", "Shanghai", "Guangdong", "Zhejiang", "Jiangsu", "Sichuan", "Shandong"}; 							  
			return states;
		}

		else if(country == "Colombia"){
			String[] states = {"Bogota", "Antioquia", "Cundinamarca", "Valle del Cauca", "Santander", "Bolivar"}; 							  
			return states;
		}

		else if(country == "Comoros"){
			String[] states = {"Grande Comore", "Anjouan", "Moheli"};
			return states;
		}

		else if(country == "Congo"){
			String[] states = {"Brazzaville", "Bouenza", "Cuvette", "Kouilou", "Likouala", "Niari"};
		    return states;
		}

		else if(country == "Costa Rica"){
			String[] states = {"San Jose", "Alajuela", "Cartago", "Heredia", "Guanacaste", "Puntarenas", "Limon"};						   
			return states;
		}

		else if(country == "Cote d'Ivoire"){
			String[] states = {"Abidjan", "Yamoussoukro", "Bouake", "San Pedro", "Korhogo", "Daloa"};							   
			return states;
		}

		else if(country == "Croatia"){
			String[] states = {"Zagreb", "Split-Dalmatia", "Primorje-Gorski Kotar", "Osijek-Baranja", "Istria"};							   
			return states;
		}

		else if(country == "Cuba"){
			String[] states = {"Havana", "Santiago de Cuba", "Camaguey", "Holguin", "Villa Clara"};							   
			return states;
		}

		else if(country == "Cyprus"){
			String[] states = {"Nicosia", "Limassol", "Larnaca", "Famagusta", "Paphos"};
			return states;
		}
		
		else if(country == "Czechia"){
			String[] states = {"Prague", "South Bohemian", "South Moravian", "Karlovy Vary", "Hradec Kralove", "Liberec", "Moravian-Silesian"};							   
			return states;
		}

		else if(country == "Democratic Republic of the Congo"){
			String[] states = {"Kinshasa", "Kongo Central", "Kwango", "Kwilu", "Mai-Ndombe", "Kasai", "Katanga"};					   
			return states;
		}

		else if(country == "Denmark"){
			String[] states = {"Capital Region", "Central Denmark", "North Denmark", "Region Zealand", "Southern Denmark"};							   
			return states;
		}

		else if(country == "Djibouti"){
			String[] states = {"Ali Sabieh", "Arta", "Dikhil", "Obock", "Tadjourah"};
			return states;
		}

		else if(country == "Dominica"){
			String[] states = {"Saint Andrew", "Saint David", "Saint George", "Saint John", "Saint Joseph", "Saint Luke"};							   
			return states;
		}

		else if(country == "Dominican Republic"){
			String[] states = {"Santo Domingo", "Santiago", "La Vega", "San Cristobal", "Puerto Plata", "San Pedro de Macoris"};							   
			return states;
		}

		else if(country == "Ecuador"){
			String[] states = {"Pichincha", "Guayas", "Azuay", "Manabi", "El Oro", "Loja"};							   
			return states;
		}

		else if(country == "Egypt"){
			String[] states = {"Cairo", "Giza", "Alexandria", "Dakahlia", "Red Sea", "Aswan"};							   
			return states;
		}

		else if(country == "El Salvador"){
			String[] states = {"San Salvador", "Santa Ana", "San Miguel", "La Libertad", "Usulutan"};							   
			return states;
		}

		else if(country == "Equatorial Guinea"){
			String[] states = {"Bioko Norte", "Bioko Sur", "Centro Sur", "Kie-Ntem", "Litoral"};							   
			return states;
		}

		else if(country == "Eritrea"){
			String[] states = {"Anseba", "Debub", "Gash-Barka", "Maekel", "Northern Red Sea", "Southern Red Sea"};
			return states;
		}

		else if(country == "Estonia"){
			String[] states = {"Harju", "Tartu", "Ida-Viru", "Parnu", "Saare"};
			return states;
		}

		else if(country == "Eswatini"){
			String[] states = {"Hhohho", "Lubombo", "Manzini", "Shiselweni"};
			return states;
		}

		else if(country == "Ethiopia"){
			String[] states = {"Addis Ababa", "Oromia", "Amhara", "Tigray", "Somali", "Afar"};
			return states;
		}

		else if(country == "Fiji"){
			String[] states = {"Central", "Eastern", "Northern", "Western"};
			return states;
		}

		else if(country == "Finland"){
			String[] states = {"Uusimaa", "Lapland", "Pirkanmaa", "North Ostrobothnia", "South Karelia"};
			return states;
		}

		else if(country == "France"){
			String[] states = {"Ile-de-France", "Provence-Alpes-Cote d'Azur", "Occitanie", "Nouvelle-Aquitaine", "Auvergne-Rhone-Alpes"};
			return states;
		}

		else if(country == "Gabon"){
			String[] states = {"Estuaire", "Haut-Ogooue", "Moyen-Ogooue", "Ngounie", "Nyanga"};
			return states;
		}

		else if(country == "Gambia"){
			String[] states = {"Banjul", "Kanifing", "Brikama", "Mansakonko", "Kerewan"};
			return states;
		}

		else if(country == "Georgia"){
			String[] states = {"Tbilisi", "Adjara", "Imereti", "Kakheti", "Kvemo Kartli"};
			return states;
		}
		
		else if(country == "Germany"){
			String[] states = {"Bavaria", "Baden-Wurttemberg", "North Rhine-Westphalia", "Hesse", "Saxony", "Lower Saxony", "Brandenburg", "Thuringia"};
			return states;
		}

		else if(country == "Ghana"){
			String[] states = {"Greater Accra", "Ashanti", "Western", "Eastern", "Central", "Northern"};
			return states;
		}

		else if(country == "Greece"){
			String[] states = {"Attica", "Central Macedonia", "Crete", "Thessaly", "Western Greece"};
			return states;
		}

		else if(country == "Grenada"){
			String[] states = {"Saint George", "Saint Andrew", "Saint David", "Saint Patrick", "Carriacou"};
			return states;
		}

		else if(country == "Guatemala"){
			String[] states = {"Guatemala", "Alta Verapaz", "Baja Verapaz", "Escuintla", "Petén", "Quetzaltenango"};
			return states;
		}

		else if(country == "Guinea"){
			String[] states = {"Conakry", "Kindia", "Labe", "Mamou", "Nzerekore", "Boke"};
			return states;
		}

		else if(country == "Guinea-Bissau"){
			String[] states = {"Bissau", "Bafata", "Gabu", "Oio", "Cacheu"};
			return states;
		}

		else if(country == "Guyana"){
			String[] states = {"Demerara-Mahaica", "Pomeroon-Supenaam", "Essequibo Islands-West Demerara", "Upper Takutu-Upper Essequibo"};
			return states;
		}

		else if(country == "Haiti"){
			String[] states = {"Ouest", "Nord", "Artibonite", "Sud", "Centre"};
			return states;
		}

		else if(country == "Holy See"){
			String[] states = {"Vatican City"};
			return states;
		}

		else if(country == "Honduras"){
			String[] states = {"Cortes", "Francisco Morazan", "Atlantida", "Yoro", "Olancho"};
			return states;
		}

		else if(country == "Hungary"){
			String[] states = {"Budapest", "Pest", "Borsod-Abauj-Zemplen", "Gyor-Moson-Sopron"};
			return states;
		}

		else if(country == "Iceland"){
			String[] states = {"Capital Region", "Southern Peninsula", "Westfjords", "North Iceland"};
			return states;
		}

		else if(country == "India"){
			String[] states = {"Karnataka", "Maharashtra", "Tamil Nadu", "Uttar Pradesh", "Kerala", "Rajasthan", "Gujarat", "West Bengal", "Punjab", "Haryana"};
			return states;
		}

		else if(country == "Indonesia"){
			String[] states = {"Jakarta", "West Java", "Central Java", "East Java", "Bali", "Sumatra", "Kalimantan", "Sulawesi"};
			return states;
		}

		else if(country == "Iran"){
			String[] states = {"Tehran", "Isfahan", "Fars", "Khorasan Razavi", "Mazandaran"};
			return states;
		}

		else if(country == "Iraq"){
			String[] states = {"Baghdad", "Basra", "Nineveh", "Erbil", "Karbala"};
			return states;
		}

		else if(country == "Ireland"){
			String[] states = {"Dublin", "Cork", "Galway", "Limerick"};
			return states;
		}

		else if(country == "Israel"){
			String[] states = {"Tel Aviv", "Jerusalem", "Haifa", "Central District"};
			return states;
		}

		else if(country == "Italy"){
			String[] states = {"Lombardy", "Lazio", "Campania", "Sicily", "Veneto", "Tuscany", "Piedmont"};
			return states;
		}

		else if(country == "Jamaica"){
			String[] states = {"Kingston", "Saint Andrew", "Saint James", "Clarendon"};
			return states;
		}

		else if(country == "Japan"){
			String[] states = {"Tokyo", "Osaka", "Kyoto", "Hokkaido", "Fukuoka", "Aichi", "Hiroshima"};
			return states;
		}

		else if(country == "Jordan"){
			String[] states = {"Amman", "Irbid", "Zarqa", "Aqaba"};
			return states;
		}

		else if(country == "Kazakhstan"){
			String[] states = {"Almaty", "Nur-Sultan", "Shymkent", "Karaganda", "Aktobe"};
			return states;
		}

		else if(country == "Kenya"){
			String[] states = {"Nairobi", "Mombasa", "Kisumu", "Nakuru", "Eldoret"};
			return states;
		}

		else if(country == "Kiribati"){
			String[] states = {"Gilbert Islands", "Line Islands", "Phoenix Islands"};
			return states;
		}

		else if(country == "Kuwait"){
			String[] states = {"Al Asimah", "Hawalli", "Farwaniya", "Ahmadi"};
			return states;
		}
		
		else if(country == "Kyrgyzstan"){
			String[] states = {"Bishkek", "Osh", "Chuy", "Issyk-Kul", "Jalal-Abad", "Naryn", "Talas", "Batken"};
			return states;
		}

		else if(country == "Laos"){
			String[] states = {"Vientiane", "Luang Prabang", "Savannakhet", "Champasak", "Xieng Khouang"};
			return states;
		}

		else if(country == "Latvia"){
			String[] states = {"Riga", "Daugavpils", "Liepaja", "Jelgava"};
			return states;
		}

		else if(country == "Lebanon"){
			String[] states = {"Beirut", "Mount Lebanon", "North Lebanon", "South Lebanon", "Bekaa"};
			return states;
		}

		else if(country == "Lesotho"){
			String[] states = {"Maseru", "Leribe", "Berea", "Mafeteng"};
			return states;
		}

		else if(country == "Liberia"){
			String[] states = {"Montserrado", "Nimba", "Bong", "Lofa"};
			return states;
		}

		else if(country == "Libya"){
			String[] states = {"Tripoli", "Benghazi", "Misrata", "Sabha"};
			return states;
		}

		else if(country == "Liechtenstein"){
			String[] states = {"Vaduz", "Schaan", "Balzers", "Triesen"};
			return states;
		}

		else if(country == "Lithuania"){
			String[] states = {"Vilnius", "Kaunas", "Klaipeda", "Siauliai"};
			return states;
		}

		else if(country == "Luxembourg"){
			String[] states = {"Luxembourg", "Esch-sur-Alzette", "Differdange"};
			return states;
		}

		else if(country == "Madagascar"){
			String[] states = {"Antananarivo", "Toamasina", "Fianarantsoa", "Mahajanga", "Toliara"};
			return states;
		}

		else if(country == "Malawi"){
			String[] states = {"Lilongwe", "Blantyre", "Mzuzu", "Zomba"};
			return states;
		}

		else if(country == "Malaysia"){
			String[] states = {"Selangor", "Johor", "Penang", "Perak", "Sabah", "Sarawak", "Kedah"};
			return states;
		}

		else if(country == "Maldives"){
			String[] states = {"Male", "Addu City", "Fuvahmulah"};
			return states;
		}

		else if(country == "Mali"){
			String[] states = {"Bamako", "Kayes", "Sikasso", "Mopti", "Timbuktu"};
			return states;
		}

		else if(country == "Malta"){
			String[] states = {"Valletta", "Birkirkara", "Mosta", "Sliema"};
			return states;
		}

		else if(country == "Marshall Islands"){
			String[] states = {"Majuro", "Ebeye", "Jaluit"};
			return states;
		}

		else if(country == "Maurtania"){
			String[] states = {"Nouakchott", "Nouadhibou", "Kaedi", "Rosso"};
			return states;
		}

		else if(country == "Mauritius"){
			String[] states = {"Port Louis", "Beau Bassin-Rose Hill", "Vacoas-Phoenix"};
			return states;
		}

		else if(country == "Mexico"){
			String[] states = {"Mexico City", "Jalisco", "Nuevo Leon", "Puebla", "Guanajuato", "Chiapas", "Yucatan"};
			return states;
		}

		else if(country == "Micronesia"){
			String[] states = {"Yap", "Chuuk", "Pohnpei", "Kosrae"};
			return states;
		}

		else if(country == "Moldova"){
			String[] states = {"Chisinau", "Balti", "Tiraspol"};
			return states;
		}

		else if(country == "Monaco"){
			String[] states = {"Monaco"};
			return states;
		}

		else if(country == "Mongolia"){
			String[] states = {"Ulaanbaatar", "Erdenet", "Darkhan"};
			return states;
		}

		else if(country == "Montenegro"){
			String[] states = {"Podgorica", "Niksic", "Budva", "Kotor"};
			return states;
		}

		else if(country == "Morocco"){
			String[] states = {"Casablanca", "Rabat", "Marrakesh", "Fes", "Tangier"};
			return states;
		}

		else if(country == "Mozambique"){
			String[] states = {"Maputo", "Beira", "Nampula", "Matola"};
			return states;
		}

		else if(country == "Myanmar"){
			String[] states = {"Yangon", "Mandalay", "Naypyidaw", "Bago"};
			return states;
		}

		else if(country == "Namibia"){
			String[] states = {"Windhoek", "Walvis Bay", "Swakopmund"};
			return states;
		}

		else if(country == "Nauru"){
			String[] states = {"Yaren"};
			return states;
		}

		else if(country == "Nepal"){
			String[] states = {"Province No. 1", "Madhesh", "Bagmati", "Gandaki", "Lumbini", "Karnali", "Sudurpashchim"};
			return states;
		}
		
		else if(country == "Netherlands"){
			String[] states = {"North Holland", "South Holland", "Utrecht", "Gelderland", "North Brabant"};
			return states;
		}

		else if(country == "New Zealand"){
			String[] states = {"Auckland", "Wellington", "Canterbury", "Waikato", "Otago"};
			return states;
		}

		else if(country == "Nicaragua"){
			String[] states = {"Managua", "Leon", "Granada", "Matagalpa"};
			return states;
		}

		else if(country == "Niger"){
			String[] states = {"Niamey", "Zinder", "Maradi", "Agadez"};
			return states;
		}

		else if(country == "Nigeria"){
			String[] states = {"Lagos", "Kano", "Rivers", "Kaduna", "Oyo", "Abuja"};
			return states;
		}

		else if(country == "North Korea"){
			String[] states = {"Pyongyang", "South Pyongan", "North Hamgyong", "Kangwon"};
			return states;
		}

		else if(country == "North Macedonia"){
			String[] states = {"Skopje", "Bitola", "Kumanovo", "Ohrid"};
			return states;
		}

		else if(country == "Norway"){
			String[] states = {"Oslo", "Viken", "Vestland", "Trondelag", "Nordland"};
			return states;
		}

		else if(country == "Oman"){
			String[] states = {"Muscat", "Dhofar", "Al Batinah", "Ad Dakhiliyah"};
			return states;
		}

		else if(country == "Pakistan"){
			String[] states = {"Punjab", "Sindh", "Khyber Pakhtunkhwa", "Balochistan"};
			return states;
		}

		else if(country == "Palau"){
			String[] states = {"Koror", "Airai", "Melekeok"};
			return states;
		}

		else if(country == "Palestine State"){
			String[] states = {"West Bank", "Gaza Strip"};
			return states;
		}

		else if(country == "Panama"){
			String[] states = {"Panama Province", "Chiriqui", "Colon", "Veraguas"};
			return states;
		}

		else if(country == "Papua New Guinea"){
			String[] states = {"Port Moresby", "Morobe", "Madang", "Eastern Highlands"};
			return states;
		}

		else if(country == "Paraguay"){
			String[] states = {"Asuncion", "Central", "Alto Parana", "Itapua"};
			return states;
		}

		else if(country == "Peru"){
			String[] states = {"Lima", "Cusco", "Arequipa", "La Libertad"};
			return states;
		}

		else if(country == "Philippines"){
			String[] states = {"Metro Manila", "Cebu", "Davao del Sur", "Laguna"};
			return states;
		}

		else if(country == "Poland"){
			String[] states = {"Mazowieckie", "Malopolskie", "Slaskie", "Wielkopolskie"};
			return states;
		}

		else if(country == "Portugal"){
			String[] states = {"Lisbon", "Porto", "Algarve", "Madeira"};
			return states;
		}

		else if(country == "Qatar"){
			String[] states = {"Doha", "Al Rayyan", "Al Wakrah"};
			return states;
		}

		else if(country == "Romania"){
			String[] states = {"Bucharest", "Cluj", "Timis", "Iasi"};
			return states;
		}

		else if(country == "Russia"){
			String[] states = {"Moscow", "Saint Petersburg", "Novosibirsk", "Yekaterinburg"};
			return states;
		}

		else if(country == "Rwanda"){
			String[] states = {"Kigali", "Eastern Province", "Western Province", "Northern Province", "Southern Province"};
			return states;
		}

		else if(country == "Saint Kitts and Nevis"){
			String[] states = {"Saint Kitts", "Nevis"};
			return states;
		}
		
		else if(country == "Saint Lucia"){
			String[] states = {"Castries", "Soufriere", "Vieux Fort"};
			return states;
		}

		else if(country == "Saint Vincent and the Grenadines"){
			String[] states = {"Kingstown", "Grenadines"};
			return states;
		}

		else if(country == "Samoa"){
			String[] states = {"Apia", "Upolu", "Savaii"};
			return states;
		}

		else if(country == "San Marino"){
			String[] states = {"San Marino City", "Serravalle", "Borgo Maggiore"};
			return states;
		}

		else if(country == "Sao Tome and Principe"){
			String[] states = {"Sao Tome", "Principe"};
			return states;
		}

		else if(country == "Saudi Arabia"){
			String[] states = {"Riyadh", "Makkah", "Eastern Province", "Madinah"};
			return states;
		}

		else if(country == "Senegal"){
			String[] states = {"Dakar", "Thiès", "Saint-Louis", "Kaolack"};
			return states;
		}

		else if(country == "Serbia"){
			String[] states = {"Belgrade", "Vojvodina", "Nisava", "Sumadija"};
			return states;
		}

		else if(country == "Seychelles"){
			String[] states = {"Mahé", "Praslin", "La Digue"};
			return states;
		}

		else if(country == "Sierra Leone"){
			String[] states = {"Freetown", "Bo", "Kenema", "Makeni"};
			return states;
		}

		else if(country == "Singapore"){
			String[] states = {"Central Region", "East Region", "North Region", "West Region"};
			return states;
		}

		else if(country == "Slovakia"){
			String[] states = {"Bratislava", "Kosice", "Presov", "Zilina"};
			return states;
		}

		else if(country == "Slovenia"){
			String[] states = {"Ljubljana", "Maribor", "Celje", "Kranj"};
			return states;
		}

		else if(country == "Solomon Islands"){
			String[] states = {"Honiara", "Malaita", "Western Province"};
			return states;
		}

		else if(country == "Somalia"){
			String[] states = {"Mogadishu", "Puntland", "Somaliland"};
			return states;
		}

		else if(country == "South Africa"){
			String[] states = {"Gauteng", "Western Cape", "KwaZulu-Natal", "Eastern Cape"};
			return states;
		}

		else if(country == "South Korea"){
			String[] states = {"Seoul", "Busan", "Incheon", "Daegu"};
			return states;
		}

		else if(country == "South Sudan"){
			String[] states = {"Juba", "Central Equatoria", "Upper Nile"};
			return states;
		}

		else if(country == "Spain"){
			String[] states = {"Madrid", "Catalonia", "Andalusia", "Valencia"};
			return states;
		}
		
		else if(country == "Sri Lanka"){
			String[] states = {"Colombo", "Kandy", "Galle", "Jaffna"};
			return states;
		}

		else if(country == "Sudan"){
			String[] states = {"Khartoum", "Darfur", "Kordofan", "Gezira"};
			return states;
		}

		else if(country == "Suriname"){
			String[] states = {"Paramaribo", "Wanica", "Nickerie"};
			return states;
		}

		else if(country == "Sweden"){
			String[] states = {"Stockholm", "Gothenburg", "Skane", "Uppsala"};
			return states;
		}

		else if(country == "Switzerland"){
			String[] states = {"Zurich", "Geneva", "Bern", "Basel"};
			return states;
		}

		else if(country == "Syria"){
			String[] states = {"Damascus", "Aleppo", "Homs", "Latakia"};
			return states;
		}

		else if(country == "Tajikistan"){
			String[] states = {"Dushanbe", "Sughd", "Khatlon"};
			return states;
		}

		else if(country == "Tanzania"){
			String[] states = {"Dodoma", "Dar es Salaam", "Arusha", "Mwanza"};
			return states;
		}

		else if(country == "Thailand"){
			String[] states = {"Bangkok", "Chiang Mai", "Phuket", "Chonburi"};
			return states;
		}

		else if(country == "Timor-Leste"){
			String[] states = {"Dili", "Baucau", "Ermera"};
			return states;
		}

		else if(country == "Togo"){
			String[] states = {"Lome", "Maritime", "Plateaux"};
			return states;
		}

		else if(country == "Tonga"){
			String[] states = {"Tongatapu", "Vava'u", "Ha'apai"};
			return states;
		}

		else if(country == "Trinidad and Tobago"){
			String[] states = {"Port of Spain", "San Fernando", "Tobago"};
			return states;
		}

		else if(country == "Tunisia"){
			String[] states = {"Tunis", "Sfax", "Sousse", "Kairouan"};
			return states;
		}

		else if(country == "Turkey"){
			String[] states = {"Istanbul", "Ankara", "Izmir", "Antalya"};
			return states;
		}

		else if(country == "Turmenistan"){
			String[] states = {"Ashgabat", "Ahal", "Dashoguz"};
			return states;
		}

		else if(country == "Tuvalu"){
			String[] states = {"Funafuti", "Nanumea"};
			return states;
		}

		else if(country == "Uganda"){
			String[] states = {"Kampala", "Central Region", "Northern Region"};
			return states;
		}

		else if(country == "Ukraine"){
			String[] states = {"Kyiv", "Lviv", "Odessa", "Kharkiv"};
			return states;
		}

		else if(country == "United Arab Emirates"){
			String[] states = {"Dubai", "Abu Dhabi", "Sharjah", "Ajman"};
			return states;
		}

		else if(country == "United Kingdom"){
			String[] states = {"England", "Scotland", "Wales", "Northern Ireland"};
			return states;
		}

		else if(country == "United States of America"){
			String[] states = {"California", "Texas", "Florida", "New York"};
			return states;
		}

		else if(country == "Uruguay"){
			String[] states = {"Montevideo", "Canelones", "Salto"};
			return states;
		}

		else if(country == "Uzbekistan"){
			String[] states = {"Tashkent", "Samarkand", "Bukhara"};
			return states;
		}

		else if(country == "Vanuatu"){
			String[] states = {"Port Vila", "Espiritu Santo"};
			return states;
		}

		else if(country == "Venezuela"){
			String[] states = {"Caracas", "Zulia", "Miranda"};
			return states;
		}

		else if(country == "Vietnam"){
			String[] states = {"Hanoi", "Ho Chi Minh City", "Da Nang"};
			return states;
		}

		else if(country == "Yemen"){
			String[] states = {"Sanaa", "Aden", "Taiz"};
			return states;
		}

		else if(country == "Zambia"){
			String[] states = {"Lusaka", "Copperbelt", "Central Province"};
			return states;
		}

		else if(country == "Zimbabwe"){
			String[] states = {"Harare", "Bulawayo", "Manicaland"};
			return states;
		}
		
		else System.out.println(country + " not found");
		
	return null;
	}
}