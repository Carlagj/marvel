package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository


/*
clase encargada de gestionar las fuentes de datos : xml, base de datos, api
 */
class SuperHeroDataRepository (
    private val xmlLocalDataSource: SuperHeroXmlLocalDataSource,
    val apiRemoteDataSource: SuperHeroApiRemoteDataSource) :
    SuperHeroRepository{

   /* override suspend fun getAll(): List<SuperHero> {
        return apiRemoteDataSource.getSuperHeroes()
    }*/

    override suspend fun getAll(): Result<List<SuperHero>> {
        return apiRemoteDataSource.getSuperHeroes()

            /*return apiRemoteDataSource.getSuperHeroes().fold(
                onSuccess = { Result.success(it) },
                onFailure = { Result.failure(ErrorApp.RemoteData) }
            )*/
        }
    }

   /* override fun getAll(): List<SuperHero> {
        return listOf(SuperHero("0","SuperMan","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("1","SuperMan2","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("2","SuperMan3","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("3","SuperMan4","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("4","SuperMan5","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("5","SuperMan6","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("6","SuperMan7","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("7","SuperMan8","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("8","SuperMan9","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg",""),
            SuperHero("9","SuperMan10","Super-man","https://cdn.pixabay.com/photo/2023/06/25/14/19/superman-8087402_1280.jpg","")

        )

        //return xmlLocalDataSource.findAll()*/
    //}
